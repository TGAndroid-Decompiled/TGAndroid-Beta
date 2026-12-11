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
public final class i0f extends mo6 {
    public static final hb4[] w = {g18.c};
    public static final psf x = psf.c;
    public final Context d;
    public final mmb e;
    public final fsf f;
    public final qec h;
    public boolean n;
    public boolean r;
    public ysf s;

    public i0f(zl7 zl7Var, mmb mmbVar, fsf fsfVar, qec qecVar) {
        super((byte) 1);
        this.n = true;
        f5f.i(zl7Var, "MlKitContext can not be null");
        f5f.i(mmbVar, "SubjectSegmenterOptions can not be null");
        this.d = zl7Var.b();
        this.e = mmbVar;
        this.f = fsfVar;
        this.h = qecVar;
    }

    @Override
    public final synchronized void d() {
        IInterface tcdVar;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        boolean z = false;
        try {
            z = ((km7) Tasks.await(new k55(this.d, zd4.p, wo.g, j55.c).f(new rif(w, (byte) 1)).addOnFailureListener(new Object()))).a;
        } catch (InterruptedException | ExecutionException e) {
            Log.e("OptionalModuleUtils", "Failed to complete the task of features availability check", e);
        }
        if (!z) {
            if (!this.r) {
                g18.b(this.d, w);
                this.r = true;
            }
            i(ajf.OPTIONAL_MODULE_NOT_AVAILABLE, elapsedRealtime);
            throw new am7("Waiting for the subject segmentation optional module to be downloaded. Please wait.", 14);
        }
        try {
            ysf ysfVar = this.s;
            if (ysfVar == null) {
                IBinder b = fv3.c(this.d, fv3.b, "com.google.android.gms.mlkit_subject_segmentation").b("com.google.android.gms.mlkit.segmentation.subject.SubjectSegmenterCreator");
                int i = btf.a;
                if (b == null) {
                    tcdVar = null;
                } else {
                    IInterface queryLocalInterface = b.queryLocalInterface("com.google.mlkit.vision.segmentation.subject.aidls.ISubjectSegmenterCreator");
                    if (queryLocalInterface instanceof ctf) {
                        tcdVar = (ctf) queryLocalInterface;
                    } else {
                        tcdVar = new tcd(b, "com.google.mlkit.vision.segmentation.subject.aidls.ISubjectSegmenterCreator", (byte) 8);
                    }
                }
                hy7 hy7Var = new hy7(this.d);
                this.e.getClass();
                mmb mmbVar = this.e;
                ysfVar = ((atf) tcdVar).Z(hy7Var, new itf(false, mmbVar.a, mmbVar.b, false, mmbVar.c));
                this.s = ysfVar;
            }
            try {
                ysfVar.getClass();
                Parcel obtain = Parcel.obtain();
                obtain.writeInterfaceToken(ysfVar.c);
                ysfVar.V(obtain, 1);
                i(ajf.NO_ERROR, elapsedRealtime);
            } catch (RemoteException e2) {
                i(ajf.OPTIONAL_MODULE_INIT_ERROR, elapsedRealtime);
                throw new am7("Failed to init module subject segmenter", e2);
            }
        } catch (Exception e3) {
            i(ajf.OPTIONAL_MODULE_CREATE_ERROR, elapsedRealtime);
            throw new am7("Failed to load subject segmentation module", e3);
        }
    }

    @Override
    public final synchronized void e() {
        try {
            ysf ysfVar = this.s;
            if (ysfVar != null) {
                Parcel obtain = Parcel.obtain();
                obtain.writeInterfaceToken(ysfVar.c);
                ysfVar.V(obtain, 2);
            }
            this.s = null;
        } catch (RemoteException unused) {
            Log.e("SubjectSegmenterTask", "Failed to release subject segmenter");
            this.s = null;
        }
        this.n = true;
        fsf fsfVar = this.f;
        djf djfVar = djf.ON_DEVICE_SUBJECT_SEGMENTATION_CLOSE;
        fsfVar.getClass();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (fsfVar.d(djfVar, elapsedRealtime)) {
            fsfVar.i.put(djfVar, Long.valueOf(elapsedRealtime));
            ?? obj = new Object();
            obj.c = jif.TYPE_THIN;
            gwb.c(1, new ne1(fsfVar, new ny((qg4) obj, 0), djfVar, fsfVar.c(), (byte) 5));
        }
    }

    @Override
    public final Object h(vv5 vv5Var) {
        kmb kmbVar;
        synchronized (this) {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            ysf ysfVar = this.s;
            f5f.h(ysfVar);
            ssf ssfVar = new ssf(-1, vv5Var.b, vv5Var.c, SystemClock.elapsedRealtime(), w5e.a(vv5Var.d));
            Bitmap bitmap = vv5Var.a;
            f5f.h(bitmap);
            try {
                gtf Z = ysfVar.Z(new hy7(bitmap), ssfVar);
                ArrayList arrayList = new ArrayList();
                if (this.e.b) {
                    ArrayList arrayList2 = Z.a;
                    int size = arrayList2.size();
                    int i = 0;
                    while (i < size) {
                        Object obj = arrayList2.get(i);
                        i++;
                        etf etfVar = (etf) obj;
                        float[] fArr = etfVar.a;
                        if (fArr != null) {
                            FloatBuffer allocate = FloatBuffer.allocate(fArr.length);
                            allocate.put(fArr);
                            allocate.rewind();
                        }
                        arrayList.add(new jmb(etfVar.b, etfVar.c, etfVar.d, etfVar.e, etfVar.f));
                    }
                }
                j(ajf.NO_ERROR, elapsedRealtime, this.n, vv5Var, Z);
                this.n = false;
                float[] fArr2 = Z.b;
                if (fArr2 != null) {
                    FloatBuffer allocate2 = FloatBuffer.allocate(fArr2.length);
                    allocate2.put(fArr2);
                    allocate2.rewind();
                }
                kmbVar = new kmb(arrayList);
            } catch (RemoteException e) {
                j(ajf.OPTIONAL_MODULE_INFERENCE_ERROR, elapsedRealtime, this.n, vv5Var, null);
                throw new am7("Failed to run thin subject segmenter.", e);
            }
        }
        return kmbVar;
    }

    public final void i(ajf ajfVar, long j) {
        this.f.b(new t30(j, this, ajfVar), djf.ON_DEVICE_SUBJECT_SEGMENTATION_LOAD);
    }

    public final void j(ajf ajfVar, long j, boolean z, vv5 vv5Var, gtf gtfVar) {
        long elapsedRealtime = SystemClock.elapsedRealtime() - j;
        this.f.b(new irc(this, elapsedRealtime, ajfVar, z, vv5Var, gtfVar), djf.ON_DEVICE_SUBJECT_SEGMENTATION_INFERENCE);
        r0e r0eVar = new r0e((byte) 5);
        r0eVar.d = this.e.a();
        r0eVar.b = ajfVar;
        r0eVar.c = Boolean.valueOf(z);
        x5e x5eVar = new x5e(r0eVar);
        djf djfVar = djf.UNKNOWN_EVENT;
        gwb.c(1, new ihf(this.f, x5eVar, elapsedRealtime));
        long currentTimeMillis = System.currentTimeMillis();
        long j2 = currentTimeMillis - elapsedRealtime;
        qec qecVar = this.h;
        short s = ajfVar.a;
        synchronized (qecVar) {
            long elapsedRealtime2 = SystemClock.elapsedRealtime();
            if (((AtomicLong) qecVar.c).get() != -1 && elapsedRealtime2 - ((AtomicLong) qecVar.c).get() <= 1800000) {
                return;
            }
            ((zd4) qecVar.b).i(new rsb(0, Arrays.asList(new rl7(24336, s, 0, j2, currentTimeMillis, null, null, 0, -1)))).addOnFailureListener(new xi2(qecVar, elapsedRealtime2, (byte) 12));
        }
    }
}
