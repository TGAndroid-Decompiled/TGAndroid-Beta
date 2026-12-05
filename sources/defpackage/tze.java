package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.os.SystemClock;
import android.util.Log;
import com.google.android.gms.tasks.Tasks;
import java.nio.FloatBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.atomic.AtomicLong;
public final class tze extends cn6 {
    public static final ab4[] w = {f08.c};
    public static final yrf x = yrf.c;
    public final Context d;
    public final nlb e;
    public final orf f;
    public final dkb h;
    public boolean n;
    public boolean r;
    public hsf s;

    public tze(al7 al7Var, nlb nlbVar, orf orfVar, dkb dkbVar) {
        super((byte) 1);
        this.n = true;
        n4f.i(al7Var, "MlKitContext can not be null");
        n4f.i(nlbVar, "SubjectSegmenterOptions can not be null");
        this.d = al7Var.b();
        this.e = nlbVar;
        this.f = orfVar;
        this.h = dkbVar;
    }

    @Override
    public final synchronized void d() {
        IInterface bcdVar;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        boolean z = false;
        try {
            z = ((ll7) Tasks.await(new a45(this.d, sd4.p, ko.g, z35.c).f(new aif(w, (byte) 1)).addOnFailureListener(new Object()))).a;
        } catch (InterruptedException | ExecutionException e) {
            Log.e("OptionalModuleUtils", "Failed to complete the task of features availability check", e);
        }
        if (!z) {
            if (!this.r) {
                f08.b(this.d, w);
                this.r = true;
            }
            i(jif.OPTIONAL_MODULE_NOT_AVAILABLE, elapsedRealtime);
            throw new bl7("Waiting for the subject segmentation optional module to be downloaded. Please wait.", 14);
        }
        try {
            hsf hsfVar = this.s;
            if (hsfVar == null) {
                IBinder b = zu3.c(this.d, zu3.b, "com.google.android.gms.mlkit_subject_segmentation").b("com.google.android.gms.mlkit.segmentation.subject.SubjectSegmenterCreator");
                int i = ksf.a;
                if (b == null) {
                    bcdVar = null;
                } else {
                    IInterface queryLocalInterface = b.queryLocalInterface("com.google.mlkit.vision.segmentation.subject.aidls.ISubjectSegmenterCreator");
                    if (queryLocalInterface instanceof lsf) {
                        bcdVar = (lsf) queryLocalInterface;
                    } else {
                        bcdVar = new bcd(b, "com.google.mlkit.vision.segmentation.subject.aidls.ISubjectSegmenterCreator", (byte) 8);
                    }
                }
                ix7 ix7Var = new ix7(this.d);
                this.e.getClass();
                nlb nlbVar = this.e;
                hsfVar = ((jsf) bcdVar).Z(ix7Var, new rsf(false, nlbVar.a, nlbVar.b, false, nlbVar.c));
                this.s = hsfVar;
            }
            try {
                hsfVar.getClass();
                Parcel obtain = Parcel.obtain();
                obtain.writeInterfaceToken(hsfVar.c);
                hsfVar.V(obtain, 1);
                i(jif.NO_ERROR, elapsedRealtime);
            } catch (RemoteException e2) {
                i(jif.OPTIONAL_MODULE_INIT_ERROR, elapsedRealtime);
                throw new bl7("Failed to init module subject segmenter", e2);
            }
        } catch (Exception e3) {
            i(jif.OPTIONAL_MODULE_CREATE_ERROR, elapsedRealtime);
            throw new bl7("Failed to load subject segmentation module", e3);
        }
    }

    @Override
    public final synchronized void e() {
        try {
            hsf hsfVar = this.s;
            if (hsfVar != null) {
                Parcel obtain = Parcel.obtain();
                obtain.writeInterfaceToken(hsfVar.c);
                hsfVar.V(obtain, 2);
            }
            this.s = null;
        } catch (RemoteException unused) {
            Log.e("SubjectSegmenterTask", "Failed to release subject segmenter");
            this.s = null;
        }
        this.n = true;
        orf orfVar = this.f;
        mif mifVar = mif.ON_DEVICE_SUBJECT_SEGMENTATION_CLOSE;
        orfVar.getClass();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (orfVar.d(mifVar, elapsedRealtime)) {
            orfVar.i.put(mifVar, Long.valueOf(elapsedRealtime));
            ?? obj = new Object();
            obj.c = shf.TYPE_THIN;
            wub.c(1, new ee1(orfVar, new ey((jg4) obj, 0), mifVar, orfVar.c(), (byte) 5));
        }
    }

    @Override
    public final Object h(lu5 lu5Var) {
        llb llbVar;
        synchronized (this) {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            hsf hsfVar = this.s;
            n4f.h(hsfVar);
            bsf bsfVar = new bsf(-1, lu5Var.b, lu5Var.c, SystemClock.elapsedRealtime(), f5e.a(lu5Var.d));
            Bitmap bitmap = lu5Var.a;
            n4f.h(bitmap);
            try {
                psf Z = hsfVar.Z(new ix7(bitmap), bsfVar);
                ArrayList arrayList = new ArrayList();
                if (this.e.b) {
                    ArrayList arrayList2 = Z.a;
                    int size = arrayList2.size();
                    int i = 0;
                    while (i < size) {
                        Object obj = arrayList2.get(i);
                        i++;
                        nsf nsfVar = (nsf) obj;
                        float[] fArr = nsfVar.a;
                        if (fArr != null) {
                            FloatBuffer allocate = FloatBuffer.allocate(fArr.length);
                            allocate.put(fArr);
                            allocate.rewind();
                        }
                        arrayList.add(new klb(nsfVar.b, nsfVar.c, nsfVar.d, nsfVar.e, nsfVar.f));
                    }
                }
                j(jif.NO_ERROR, elapsedRealtime, this.n, lu5Var, Z);
                this.n = false;
                float[] fArr2 = Z.b;
                if (fArr2 != null) {
                    FloatBuffer allocate2 = FloatBuffer.allocate(fArr2.length);
                    allocate2.put(fArr2);
                    allocate2.rewind();
                }
                llbVar = new llb(arrayList);
            } catch (RemoteException e) {
                j(jif.OPTIONAL_MODULE_INFERENCE_ERROR, elapsedRealtime, this.n, lu5Var, null);
                throw new bl7("Failed to run thin subject segmenter.", e);
            }
        }
        return llbVar;
    }

    public final void i(jif jifVar, long j) {
        this.f.b(new k30(j, this, jifVar), mif.ON_DEVICE_SUBJECT_SEGMENTATION_LOAD);
    }

    public final void j(jif jifVar, long j, boolean z, lu5 lu5Var, psf psfVar) {
        long elapsedRealtime = SystemClock.elapsedRealtime() - j;
        this.f.b(new sqc(this, elapsedRealtime, jifVar, z, lu5Var, psfVar), mif.ON_DEVICE_SUBJECT_SEGMENTATION_INFERENCE);
        c0e c0eVar = new c0e((byte) 4);
        c0eVar.d = this.e.a();
        c0eVar.b = jifVar;
        c0eVar.c = Boolean.valueOf(z);
        g5e g5eVar = new g5e(c0eVar);
        mif mifVar = mif.UNKNOWN_EVENT;
        wub.c(1, new rgf(this.f, g5eVar, elapsedRealtime));
        long currentTimeMillis = System.currentTimeMillis();
        long j2 = currentTimeMillis - elapsedRealtime;
        dkb dkbVar = this.h;
        short s = jifVar.a;
        synchronized (dkbVar) {
            long elapsedRealtime2 = SystemClock.elapsedRealtime();
            if (((AtomicLong) dkbVar.c).get() != -1 && elapsedRealtime2 - ((AtomicLong) dkbVar.c).get() <= 1800000) {
                return;
            }
            ((sd4) dkbVar.b).i(new trb(0, Arrays.asList(new sk7(24336, s, 0, j2, currentTimeMillis, null, null, 0, -1)))).addOnFailureListener(new oi2(dkbVar, elapsedRealtime2, (byte) 12));
        }
    }
}
