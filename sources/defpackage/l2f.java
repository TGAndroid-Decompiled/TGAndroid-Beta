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
public final class l2f extends kp6 {
    public static final xb4[] w = {m28.c};
    public static final suf x = suf.c;
    public final Context d;
    public final fob e;
    public final iuf f;
    public final qgc h;
    public boolean n;
    public boolean r;
    public bvf s;

    public l2f(zm7 zm7Var, fob fobVar, iuf iufVar, qgc qgcVar) {
        super((byte) 1);
        this.n = true;
        j7f.i(zm7Var, "MlKitContext can not be null");
        j7f.i(fobVar, "SubjectSegmenterOptions can not be null");
        this.d = zm7Var.b();
        this.e = fobVar;
        this.f = iufVar;
        this.h = qgcVar;
    }

    @Override
    public final synchronized void d() {
        IInterface uedVar;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        boolean z = false;
        try {
            z = ((kn7) Tasks.await(new c65(this.d, pe4.p, xo.g, b65.c).f(new tkf(w, (byte) 1)).addOnFailureListener(new Object()))).a;
        } catch (InterruptedException | ExecutionException e) {
            Log.e("OptionalModuleUtils", "Failed to complete the task of features availability check", e);
        }
        if (!z) {
            if (!this.r) {
                m28.b(this.d, w);
                this.r = true;
            }
            i(clf.OPTIONAL_MODULE_NOT_AVAILABLE, elapsedRealtime);
            throw new an7("Waiting for the subject segmentation optional module to be downloaded. Please wait.", 14);
        }
        try {
            bvf bvfVar = this.s;
            if (bvfVar == null) {
                IBinder b = vv3.c(this.d, vv3.b, "com.google.android.gms.mlkit_subject_segmentation").b("com.google.android.gms.mlkit.segmentation.subject.SubjectSegmenterCreator");
                int i = evf.a;
                if (b == null) {
                    uedVar = null;
                } else {
                    IInterface queryLocalInterface = b.queryLocalInterface("com.google.mlkit.vision.segmentation.subject.aidls.ISubjectSegmenterCreator");
                    if (queryLocalInterface instanceof fvf) {
                        uedVar = (fvf) queryLocalInterface;
                    } else {
                        uedVar = new ued(b, "com.google.mlkit.vision.segmentation.subject.aidls.ISubjectSegmenterCreator", (byte) 8);
                    }
                }
                hz7 hz7Var = new hz7(this.d);
                this.e.getClass();
                fob fobVar = this.e;
                bvfVar = ((dvf) uedVar).Z(hz7Var, new lvf(false, fobVar.a, fobVar.b, false, fobVar.c));
                this.s = bvfVar;
            }
            try {
                bvfVar.getClass();
                Parcel obtain = Parcel.obtain();
                obtain.writeInterfaceToken(bvfVar.c);
                bvfVar.V(obtain, 1);
                i(clf.NO_ERROR, elapsedRealtime);
            } catch (RemoteException e2) {
                i(clf.OPTIONAL_MODULE_INIT_ERROR, elapsedRealtime);
                throw new an7("Failed to init module subject segmenter", e2);
            }
        } catch (Exception e3) {
            i(clf.OPTIONAL_MODULE_CREATE_ERROR, elapsedRealtime);
            throw new an7("Failed to load subject segmentation module", e3);
        }
    }

    @Override
    public final synchronized void e() {
        try {
            bvf bvfVar = this.s;
            if (bvfVar != null) {
                Parcel obtain = Parcel.obtain();
                obtain.writeInterfaceToken(bvfVar.c);
                bvfVar.V(obtain, 2);
            }
            this.s = null;
        } catch (RemoteException unused) {
            Log.e("SubjectSegmenterTask", "Failed to release subject segmenter");
            this.s = null;
        }
        this.n = true;
        iuf iufVar = this.f;
        flf flfVar = flf.ON_DEVICE_SUBJECT_SEGMENTATION_CLOSE;
        iufVar.getClass();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (iufVar.d(flfVar, elapsedRealtime)) {
            iufVar.i.put(flfVar, Long.valueOf(elapsedRealtime));
            ?? obj = new Object();
            obj.c = lkf.TYPE_THIN;
            j4c.c(1, new re1(iufVar, new oy((gh4) obj, 0), flfVar, iufVar.c(), (byte) 5));
        }
    }

    @Override
    public final Object h(sw5 sw5Var) {
        dob dobVar;
        synchronized (this) {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            bvf bvfVar = this.s;
            j7f.h(bvfVar);
            vuf vufVar = new vuf(-1, sw5Var.b, sw5Var.c, SystemClock.elapsedRealtime(), q8e.a(sw5Var.d));
            Bitmap bitmap = sw5Var.a;
            j7f.h(bitmap);
            try {
                jvf Z = bvfVar.Z(new hz7(bitmap), vufVar);
                ArrayList arrayList = new ArrayList();
                if (this.e.b) {
                    ArrayList arrayList2 = Z.a;
                    int size = arrayList2.size();
                    int i = 0;
                    while (i < size) {
                        Object obj = arrayList2.get(i);
                        i++;
                        hvf hvfVar = (hvf) obj;
                        float[] fArr = hvfVar.a;
                        if (fArr != null) {
                            FloatBuffer allocate = FloatBuffer.allocate(fArr.length);
                            allocate.put(fArr);
                            allocate.rewind();
                        }
                        arrayList.add(new cob(hvfVar.b, hvfVar.c, hvfVar.d, hvfVar.e, hvfVar.f));
                    }
                }
                j(clf.NO_ERROR, elapsedRealtime, this.n, sw5Var, Z);
                this.n = false;
                float[] fArr2 = Z.b;
                if (fArr2 != null) {
                    FloatBuffer allocate2 = FloatBuffer.allocate(fArr2.length);
                    allocate2.put(fArr2);
                    allocate2.rewind();
                }
                dobVar = new dob(arrayList);
            } catch (RemoteException e) {
                j(clf.OPTIONAL_MODULE_INFERENCE_ERROR, elapsedRealtime, this.n, sw5Var, null);
                throw new an7("Failed to run thin subject segmenter.", e);
            }
        }
        return dobVar;
    }

    public final void i(clf clfVar, long j) {
        this.f.b(new t30(j, this, clfVar), flf.ON_DEVICE_SUBJECT_SEGMENTATION_LOAD);
    }

    public final void j(clf clfVar, long j, boolean z, sw5 sw5Var, jvf jvfVar) {
        long elapsedRealtime = SystemClock.elapsedRealtime() - j;
        this.f.b(new jtc(this, elapsedRealtime, clfVar, z, sw5Var, jvfVar), flf.ON_DEVICE_SUBJECT_SEGMENTATION_INFERENCE);
        zxd zxdVar = new zxd((byte) 6);
        zxdVar.d = this.e.a();
        zxdVar.b = clfVar;
        zxdVar.c = Boolean.valueOf(z);
        z7e z7eVar = new z7e(zxdVar);
        flf flfVar = flf.UNKNOWN_EVENT;
        j4c.c(1, new kjf(this.f, z7eVar, elapsedRealtime));
        long currentTimeMillis = System.currentTimeMillis();
        long j2 = currentTimeMillis - elapsedRealtime;
        qgc qgcVar = this.h;
        short s = clfVar.a;
        synchronized (qgcVar) {
            long elapsedRealtime2 = SystemClock.elapsedRealtime();
            if (((AtomicLong) qgcVar.c).get() != -1 && elapsedRealtime2 - ((AtomicLong) qgcVar.c).get() <= 1800000) {
                return;
            }
            ((pe4) qgcVar.b).i(new mub(0, Arrays.asList(new rm7(24336, s, 0, j2, currentTimeMillis, null, null, 0, -1)))).addOnFailureListener(new jj2(qgcVar, elapsedRealtime2, (byte) 13));
        }
    }
}
