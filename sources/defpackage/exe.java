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
public final class exe extends xl6 {
    public static final ha4[] k = {gy7.c};
    public static final jpf l = jpf.c;
    public final Context d;
    public final gjb e;
    public final zof f;
    public final pob g;
    public boolean h = true;
    public boolean i;
    public spf j;

    public exe(vj7 vj7Var, gjb gjbVar, zof zofVar, pob pobVar) {
        w1f.i(vj7Var, "MlKitContext can not be null");
        w1f.i(gjbVar, "SubjectSegmenterOptions can not be null");
        this.d = vj7Var.b();
        this.e = gjbVar;
        this.f = zofVar;
        this.g = pobVar;
    }

    @Override
    public final synchronized void b() {
        IInterface n9dVar;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        boolean z = false;
        try {
            z = ((hk7) Tasks.await(new x25(this.d, oc4.p, vn.g, w25.c).f(new lff(k, (byte) 1)).addOnFailureListener(new Object()))).a;
        } catch (InterruptedException | ExecutionException e) {
            Log.e("OptionalModuleUtils", "Failed to complete the task of features availability check", e);
        }
        if (!z) {
            if (!this.i) {
                gy7.b(this.d, k);
                this.i = true;
            }
            f(uff.OPTIONAL_MODULE_NOT_AVAILABLE, elapsedRealtime);
            throw new wj7("Waiting for the subject segmentation optional module to be downloaded. Please wait.", 14);
        }
        try {
            spf spfVar = this.j;
            if (spfVar == null) {
                IBinder b = eu3.c(this.d, eu3.b, "com.google.android.gms.mlkit_subject_segmentation").b("com.google.android.gms.mlkit.segmentation.subject.SubjectSegmenterCreator");
                int i = vpf.a;
                if (b == null) {
                    n9dVar = null;
                } else {
                    IInterface queryLocalInterface = b.queryLocalInterface("com.google.mlkit.vision.segmentation.subject.aidls.ISubjectSegmenterCreator");
                    if (queryLocalInterface instanceof wpf) {
                        n9dVar = (wpf) queryLocalInterface;
                    } else {
                        n9dVar = new n9d(b, "com.google.mlkit.vision.segmentation.subject.aidls.ISubjectSegmenterCreator", (byte) 8);
                    }
                }
                iv7 iv7Var = new iv7(this.d);
                this.e.getClass();
                gjb gjbVar = this.e;
                spfVar = ((upf) n9dVar).Z(iv7Var, new cqf(false, gjbVar.a, gjbVar.b, false, gjbVar.c));
                this.j = spfVar;
            }
            try {
                spfVar.getClass();
                Parcel obtain = Parcel.obtain();
                obtain.writeInterfaceToken(spfVar.c);
                spfVar.V(obtain, 1);
                f(uff.NO_ERROR, elapsedRealtime);
            } catch (RemoteException e2) {
                f(uff.OPTIONAL_MODULE_INIT_ERROR, elapsedRealtime);
                throw new wj7("Failed to init module subject segmenter", e2);
            }
        } catch (Exception e3) {
            f(uff.OPTIONAL_MODULE_CREATE_ERROR, elapsedRealtime);
            throw new wj7("Failed to load subject segmentation module", e3);
        }
    }

    @Override
    public final synchronized void c() {
        try {
            spf spfVar = this.j;
            if (spfVar != null) {
                Parcel obtain = Parcel.obtain();
                obtain.writeInterfaceToken(spfVar.c);
                spfVar.V(obtain, 2);
            }
            this.j = null;
        } catch (RemoteException unused) {
            Log.e("SubjectSegmenterTask", "Failed to release subject segmenter");
            this.j = null;
        }
        this.h = true;
        zof zofVar = this.f;
        xff xffVar = xff.ON_DEVICE_SUBJECT_SEGMENTATION_CLOSE;
        zofVar.getClass();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (zofVar.d(xffVar, elapsedRealtime)) {
            zofVar.i.put(xffVar, Long.valueOf(elapsedRealtime));
            ?? obj = new Object();
            obj.c = dff.TYPE_THIN;
            nsb.c(1, new rd1(zofVar, new px((ef4) obj, 0), xffVar, zofVar.c(), (byte) 5));
        }
    }

    @Override
    public final Object e(jt5 jt5Var) {
        ejb ejbVar;
        synchronized (this) {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            spf spfVar = this.j;
            w1f.h(spfVar);
            mpf mpfVar = new mpf(-1, jt5Var.b, jt5Var.c, SystemClock.elapsedRealtime(), p2e.a(jt5Var.d));
            Bitmap bitmap = jt5Var.a;
            w1f.h(bitmap);
            try {
                aqf Z = spfVar.Z(new iv7(bitmap), mpfVar);
                ArrayList arrayList = new ArrayList();
                if (this.e.b) {
                    ArrayList arrayList2 = Z.a;
                    int size = arrayList2.size();
                    int i = 0;
                    while (i < size) {
                        Object obj = arrayList2.get(i);
                        i++;
                        ypf ypfVar = (ypf) obj;
                        float[] fArr = ypfVar.a;
                        if (fArr != null) {
                            FloatBuffer allocate = FloatBuffer.allocate(fArr.length);
                            allocate.put(fArr);
                            allocate.rewind();
                        }
                        arrayList.add(new djb(ypfVar.b, ypfVar.c, ypfVar.d, ypfVar.e, ypfVar.f));
                    }
                }
                g(uff.NO_ERROR, elapsedRealtime, this.h, jt5Var, Z);
                this.h = false;
                float[] fArr2 = Z.b;
                if (fArr2 != null) {
                    FloatBuffer allocate2 = FloatBuffer.allocate(fArr2.length);
                    allocate2.put(fArr2);
                    allocate2.rewind();
                }
                ejbVar = new ejb(arrayList);
            } catch (RemoteException e) {
                g(uff.OPTIONAL_MODULE_INFERENCE_ERROR, elapsedRealtime, this.h, jt5Var, null);
                throw new wj7("Failed to run thin subject segmenter.", e);
            }
        }
        return ejbVar;
    }

    public final void f(uff uffVar, long j) {
        this.f.b(new w20(j, this, uffVar), xff.ON_DEVICE_SUBJECT_SEGMENTATION_LOAD);
    }

    public final void g(uff uffVar, long j, boolean z, jt5 jt5Var, aqf aqfVar) {
        long elapsedRealtime = SystemClock.elapsedRealtime() - j;
        this.f.b(new eoc(this, elapsedRealtime, uffVar, z, jt5Var, aqfVar), xff.ON_DEVICE_SUBJECT_SEGMENTATION_INFERENCE);
        mxd mxdVar = new mxd((byte) 4);
        mxdVar.d = this.e.a();
        mxdVar.b = uffVar;
        mxdVar.c = Boolean.valueOf(z);
        q2e q2eVar = new q2e(mxdVar);
        xff xffVar = xff.UNKNOWN_EVENT;
        nsb.c(1, new bef(this.f, q2eVar, elapsedRealtime));
        long currentTimeMillis = System.currentTimeMillis();
        long j2 = currentTimeMillis - elapsedRealtime;
        pob pobVar = this.g;
        short s = uffVar.a;
        synchronized (pobVar) {
            long elapsedRealtime2 = SystemClock.elapsedRealtime();
            if (((AtomicLong) pobVar.c).get() != -1 && elapsedRealtime2 - ((AtomicLong) pobVar.c).get() <= 1800000) {
                return;
            }
            ((oc4) pobVar.b).i(new lpb(0, Arrays.asList(new nj7(24336, s, 0, j2, currentTimeMillis, null, null, 0, -1)))).addOnFailureListener(new bi2(pobVar, elapsedRealtime2, (byte) 12));
        }
    }
}
