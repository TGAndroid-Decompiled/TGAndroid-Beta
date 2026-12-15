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
public final class n2f extends lp6 {
    public static final yb4[] w = {n28.c};
    public static final uuf x = uuf.c;
    public final Context d;
    public final iob e;
    public final kuf f;
    public final sgc h;
    public boolean n;
    public boolean r;
    public dvf s;

    public n2f(an7 an7Var, iob iobVar, kuf kufVar, sgc sgcVar) {
        super((byte) 1);
        this.n = true;
        l7f.i(an7Var, "MlKitContext can not be null");
        l7f.i(iobVar, "SubjectSegmenterOptions can not be null");
        this.d = an7Var.b();
        this.e = iobVar;
        this.f = kufVar;
        this.h = sgcVar;
    }

    @Override
    public final synchronized void d() {
        IInterface wedVar;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        boolean z = false;
        try {
            z = ((ln7) Tasks.await(new d65(this.d, qe4.p, xo.g, c65.c).f(new vkf(w, (byte) 1)).addOnFailureListener(new Object()))).a;
        } catch (InterruptedException | ExecutionException e) {
            Log.e("OptionalModuleUtils", "Failed to complete the task of features availability check", e);
        }
        if (!z) {
            if (!this.r) {
                n28.b(this.d, w);
                this.r = true;
            }
            i(elf.OPTIONAL_MODULE_NOT_AVAILABLE, elapsedRealtime);
            throw new bn7("Waiting for the subject segmentation optional module to be downloaded. Please wait.", 14);
        }
        try {
            dvf dvfVar = this.s;
            if (dvfVar == null) {
                IBinder b = wv3.c(this.d, wv3.b, "com.google.android.gms.mlkit_subject_segmentation").b("com.google.android.gms.mlkit.segmentation.subject.SubjectSegmenterCreator");
                int i = gvf.a;
                if (b == null) {
                    wedVar = null;
                } else {
                    IInterface queryLocalInterface = b.queryLocalInterface("com.google.mlkit.vision.segmentation.subject.aidls.ISubjectSegmenterCreator");
                    if (queryLocalInterface instanceof hvf) {
                        wedVar = (hvf) queryLocalInterface;
                    } else {
                        wedVar = new wed(b, "com.google.mlkit.vision.segmentation.subject.aidls.ISubjectSegmenterCreator", (byte) 8);
                    }
                }
                iz7 iz7Var = new iz7(this.d);
                this.e.getClass();
                iob iobVar = this.e;
                dvfVar = ((fvf) wedVar).Z(iz7Var, new nvf(false, iobVar.a, iobVar.b, false, iobVar.c));
                this.s = dvfVar;
            }
            try {
                dvfVar.getClass();
                Parcel obtain = Parcel.obtain();
                obtain.writeInterfaceToken(dvfVar.c);
                dvfVar.V(obtain, 1);
                i(elf.NO_ERROR, elapsedRealtime);
            } catch (RemoteException e2) {
                i(elf.OPTIONAL_MODULE_INIT_ERROR, elapsedRealtime);
                throw new bn7("Failed to init module subject segmenter", e2);
            }
        } catch (Exception e3) {
            i(elf.OPTIONAL_MODULE_CREATE_ERROR, elapsedRealtime);
            throw new bn7("Failed to load subject segmentation module", e3);
        }
    }

    @Override
    public final synchronized void e() {
        try {
            dvf dvfVar = this.s;
            if (dvfVar != null) {
                Parcel obtain = Parcel.obtain();
                obtain.writeInterfaceToken(dvfVar.c);
                dvfVar.V(obtain, 2);
            }
            this.s = null;
        } catch (RemoteException unused) {
            Log.e("SubjectSegmenterTask", "Failed to release subject segmenter");
            this.s = null;
        }
        this.n = true;
        kuf kufVar = this.f;
        hlf hlfVar = hlf.ON_DEVICE_SUBJECT_SEGMENTATION_CLOSE;
        kufVar.getClass();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (kufVar.d(hlfVar, elapsedRealtime)) {
            kufVar.i.put(hlfVar, Long.valueOf(elapsedRealtime));
            ?? obj = new Object();
            obj.c = nkf.TYPE_THIN;
            l4c.c(1, new re1(kufVar, new oy((hh4) obj, 0), hlfVar, kufVar.c(), (byte) 5));
        }
    }

    @Override
    public final Object h(tw5 tw5Var) {
        gob gobVar;
        synchronized (this) {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            dvf dvfVar = this.s;
            l7f.h(dvfVar);
            xuf xufVar = new xuf(-1, tw5Var.b, tw5Var.c, SystemClock.elapsedRealtime(), s8e.a(tw5Var.d));
            Bitmap bitmap = tw5Var.a;
            l7f.h(bitmap);
            try {
                lvf Z = dvfVar.Z(new iz7(bitmap), xufVar);
                ArrayList arrayList = new ArrayList();
                if (this.e.b) {
                    ArrayList arrayList2 = Z.a;
                    int size = arrayList2.size();
                    int i = 0;
                    while (i < size) {
                        Object obj = arrayList2.get(i);
                        i++;
                        jvf jvfVar = (jvf) obj;
                        float[] fArr = jvfVar.a;
                        if (fArr != null) {
                            FloatBuffer allocate = FloatBuffer.allocate(fArr.length);
                            allocate.put(fArr);
                            allocate.rewind();
                        }
                        arrayList.add(new fob(jvfVar.b, jvfVar.c, jvfVar.d, jvfVar.e, jvfVar.f));
                    }
                }
                j(elf.NO_ERROR, elapsedRealtime, this.n, tw5Var, Z);
                this.n = false;
                float[] fArr2 = Z.b;
                if (fArr2 != null) {
                    FloatBuffer allocate2 = FloatBuffer.allocate(fArr2.length);
                    allocate2.put(fArr2);
                    allocate2.rewind();
                }
                gobVar = new gob(arrayList);
            } catch (RemoteException e) {
                j(elf.OPTIONAL_MODULE_INFERENCE_ERROR, elapsedRealtime, this.n, tw5Var, null);
                throw new bn7("Failed to run thin subject segmenter.", e);
            }
        }
        return gobVar;
    }

    public final void i(elf elfVar, long j) {
        this.f.b(new t30(j, this, elfVar), hlf.ON_DEVICE_SUBJECT_SEGMENTATION_LOAD);
    }

    public final void j(elf elfVar, long j, boolean z, tw5 tw5Var, lvf lvfVar) {
        long elapsedRealtime = SystemClock.elapsedRealtime() - j;
        this.f.b(new ltc(this, elapsedRealtime, elfVar, z, tw5Var, lvfVar), hlf.ON_DEVICE_SUBJECT_SEGMENTATION_INFERENCE);
        byd bydVar = new byd((byte) 6);
        bydVar.d = this.e.a();
        bydVar.b = elfVar;
        bydVar.c = Boolean.valueOf(z);
        b8e b8eVar = new b8e(bydVar);
        hlf hlfVar = hlf.UNKNOWN_EVENT;
        l4c.c(1, new mjf(this.f, b8eVar, elapsedRealtime));
        long currentTimeMillis = System.currentTimeMillis();
        long j2 = currentTimeMillis - elapsedRealtime;
        sgc sgcVar = this.h;
        short s = elfVar.a;
        synchronized (sgcVar) {
            long elapsedRealtime2 = SystemClock.elapsedRealtime();
            if (((AtomicLong) sgcVar.c).get() != -1 && elapsedRealtime2 - ((AtomicLong) sgcVar.c).get() <= 1800000) {
                return;
            }
            ((qe4) sgcVar.b).i(new oub(0, Arrays.asList(new sm7(24336, s, 0, j2, currentTimeMillis, null, null, 0, -1)))).addOnFailureListener(new jj2(sgcVar, elapsedRealtime2, (byte) 13));
        }
    }
}
