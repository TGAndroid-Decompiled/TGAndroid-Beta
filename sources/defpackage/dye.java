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
public final class dye extends rm6 {
    public static final bb4[] w = {xy7.c};
    public static final kqf x = kqf.c;
    public final Context d;
    public final akb e;
    public final aqf f;
    public final qib h;
    public boolean n;
    public boolean r;
    public tqf s;

    public dye(pk7 pk7Var, akb akbVar, aqf aqfVar, qib qibVar) {
        super((byte) 1);
        this.n = true;
        v2f.i(pk7Var, "MlKitContext can not be null");
        v2f.i(akbVar, "SubjectSegmenterOptions can not be null");
        this.d = pk7Var.b();
        this.e = akbVar;
        this.f = aqfVar;
        this.h = qibVar;
    }

    @Override
    public final synchronized void d() {
        IInterface nadVar;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        boolean z = false;
        try {
            z = ((al7) Tasks.await(new r35(this.d, jd4.p, jo.g, q35.c).f(new mgf(w, (byte) 1)).addOnFailureListener(new Object()))).a;
        } catch (InterruptedException | ExecutionException e) {
            Log.e("OptionalModuleUtils", "Failed to complete the task of features availability check", e);
        }
        if (!z) {
            if (!this.r) {
                xy7.b(this.d, w);
                this.r = true;
            }
            i(vgf.OPTIONAL_MODULE_NOT_AVAILABLE, elapsedRealtime);
            throw new qk7("Waiting for the subject segmentation optional module to be downloaded. Please wait.", 14);
        }
        try {
            tqf tqfVar = this.s;
            if (tqfVar == null) {
                IBinder b = xu3.c(this.d, xu3.b, "com.google.android.gms.mlkit_subject_segmentation").b("com.google.android.gms.mlkit.segmentation.subject.SubjectSegmenterCreator");
                int i = wqf.a;
                if (b == null) {
                    nadVar = null;
                } else {
                    IInterface queryLocalInterface = b.queryLocalInterface("com.google.mlkit.vision.segmentation.subject.aidls.ISubjectSegmenterCreator");
                    if (queryLocalInterface instanceof xqf) {
                        nadVar = (xqf) queryLocalInterface;
                    } else {
                        nadVar = new nad(b, "com.google.mlkit.vision.segmentation.subject.aidls.ISubjectSegmenterCreator", (byte) 8);
                    }
                }
                zv7 zv7Var = new zv7(this.d);
                this.e.getClass();
                akb akbVar = this.e;
                tqfVar = ((vqf) nadVar).Z(zv7Var, new drf(false, akbVar.a, akbVar.b, false, akbVar.c));
                this.s = tqfVar;
            }
            try {
                tqfVar.getClass();
                Parcel obtain = Parcel.obtain();
                obtain.writeInterfaceToken(tqfVar.c);
                tqfVar.V(obtain, 1);
                i(vgf.NO_ERROR, elapsedRealtime);
            } catch (RemoteException e2) {
                i(vgf.OPTIONAL_MODULE_INIT_ERROR, elapsedRealtime);
                throw new qk7("Failed to init module subject segmenter", e2);
            }
        } catch (Exception e3) {
            i(vgf.OPTIONAL_MODULE_CREATE_ERROR, elapsedRealtime);
            throw new qk7("Failed to load subject segmentation module", e3);
        }
    }

    @Override
    public final synchronized void e() {
        try {
            tqf tqfVar = this.s;
            if (tqfVar != null) {
                Parcel obtain = Parcel.obtain();
                obtain.writeInterfaceToken(tqfVar.c);
                tqfVar.V(obtain, 2);
            }
            this.s = null;
        } catch (RemoteException unused) {
            Log.e("SubjectSegmenterTask", "Failed to release subject segmenter");
            this.s = null;
        }
        this.n = true;
        aqf aqfVar = this.f;
        ygf ygfVar = ygf.ON_DEVICE_SUBJECT_SEGMENTATION_CLOSE;
        aqfVar.getClass();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (aqfVar.d(ygfVar, elapsedRealtime)) {
            aqfVar.i.put(ygfVar, Long.valueOf(elapsedRealtime));
            ?? obj = new Object();
            obj.c = egf.TYPE_THIN;
            utb.c(1, new de1(aqfVar, new dy((zf4) obj, 0), ygfVar, aqfVar.c(), (byte) 5));
        }
    }

    @Override
    public final Object h(du5 du5Var) {
        yjb yjbVar;
        synchronized (this) {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            tqf tqfVar = this.s;
            v2f.h(tqfVar);
            nqf nqfVar = new nqf(-1, du5Var.b, du5Var.c, SystemClock.elapsedRealtime(), q3e.a(du5Var.d));
            Bitmap bitmap = du5Var.a;
            v2f.h(bitmap);
            try {
                brf Z = tqfVar.Z(new zv7(bitmap), nqfVar);
                ArrayList arrayList = new ArrayList();
                if (this.e.b) {
                    ArrayList arrayList2 = Z.a;
                    int size = arrayList2.size();
                    int i = 0;
                    while (i < size) {
                        Object obj = arrayList2.get(i);
                        i++;
                        zqf zqfVar = (zqf) obj;
                        float[] fArr = zqfVar.a;
                        if (fArr != null) {
                            FloatBuffer allocate = FloatBuffer.allocate(fArr.length);
                            allocate.put(fArr);
                            allocate.rewind();
                        }
                        arrayList.add(new xjb(zqfVar.b, zqfVar.c, zqfVar.d, zqfVar.e, zqfVar.f));
                    }
                }
                j(vgf.NO_ERROR, elapsedRealtime, this.n, du5Var, Z);
                this.n = false;
                float[] fArr2 = Z.b;
                if (fArr2 != null) {
                    FloatBuffer allocate2 = FloatBuffer.allocate(fArr2.length);
                    allocate2.put(fArr2);
                    allocate2.rewind();
                }
                yjbVar = new yjb(arrayList);
            } catch (RemoteException e) {
                j(vgf.OPTIONAL_MODULE_INFERENCE_ERROR, elapsedRealtime, this.n, du5Var, null);
                throw new qk7("Failed to run thin subject segmenter.", e);
            }
        }
        return yjbVar;
    }

    public final void i(vgf vgfVar, long j) {
        this.f.b(new j30(j, this, vgfVar), ygf.ON_DEVICE_SUBJECT_SEGMENTATION_LOAD);
    }

    public final void j(vgf vgfVar, long j, boolean z, du5 du5Var, brf brfVar) {
        long elapsedRealtime = SystemClock.elapsedRealtime() - j;
        this.f.b(new dpc(this, elapsedRealtime, vgfVar, z, du5Var, brfVar), ygf.ON_DEVICE_SUBJECT_SEGMENTATION_INFERENCE);
        nyd nydVar = new nyd((byte) 4);
        nydVar.d = this.e.a();
        nydVar.b = vgfVar;
        nydVar.c = Boolean.valueOf(z);
        r3e r3eVar = new r3e(nydVar);
        ygf ygfVar = ygf.UNKNOWN_EVENT;
        utb.c(1, new cff(this.f, r3eVar, elapsedRealtime));
        long currentTimeMillis = System.currentTimeMillis();
        long j2 = currentTimeMillis - elapsedRealtime;
        qib qibVar = this.h;
        short s = vgfVar.a;
        synchronized (qibVar) {
            long elapsedRealtime2 = SystemClock.elapsedRealtime();
            if (((AtomicLong) qibVar.c).get() != -1 && elapsedRealtime2 - ((AtomicLong) qibVar.c).get() <= 1800000) {
                return;
            }
            ((jd4) qibVar.b).i(new gqb(0, Arrays.asList(new hk7(24336, s, 0, j2, currentTimeMillis, null, null, 0, -1)))).addOnFailureListener(new oi2(qibVar, elapsedRealtime2, (byte) 12));
        }
    }
}
