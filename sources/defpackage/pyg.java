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
public final class pyg extends wv6 {
    public static final ig4[] w = {la8.c};
    public static final zn2 x = zn2.c;
    public final Context d;
    public final fyb e;
    public final lqh f;
    public final l8b h;
    public boolean n;
    public boolean r;
    public erh s;

    public pyg(bu7 bu7Var, fyb fybVar, lqh lqhVar, l8b l8bVar) {
        super((byte) 1);
        this.n = true;
        g4h.i(bu7Var, "MlKitContext can not be null");
        g4h.i(fybVar, "SubjectSegmenterOptions can not be null");
        this.d = bu7Var.b();
        this.e = fybVar;
        this.f = lqhVar;
        this.h = l8bVar;
    }

    @Override
    public final synchronized void h() {
        IInterface ebfVar;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        boolean z = false;
        try {
            z = ((mu7) Tasks.await(new vb5(this.d, aj4.p, wp.g, ub5.c).f(new xgh(w, (byte) 1)).addOnFailureListener(new Object()))).a;
        } catch (InterruptedException | ExecutionException e) {
            Log.e("OptionalModuleUtils", "Failed to complete the task of features availability check", e);
        }
        if (!z) {
            if (!this.r) {
                la8.b(this.d, w);
                this.r = true;
            }
            v(ghh.OPTIONAL_MODULE_NOT_AVAILABLE, elapsedRealtime);
            throw new cu7("Waiting for the subject segmentation optional module to be downloaded. Please wait.", 14);
        }
        try {
            erh erhVar = this.s;
            if (erhVar == null) {
                IBinder b = lz3.c(this.d, lz3.b, "com.google.android.gms.mlkit_subject_segmentation").b("com.google.android.gms.mlkit.segmentation.subject.SubjectSegmenterCreator");
                int i = hrh.a;
                if (b == null) {
                    ebfVar = null;
                } else {
                    IInterface queryLocalInterface = b.queryLocalInterface("com.google.mlkit.vision.segmentation.subject.aidls.ISubjectSegmenterCreator");
                    if (queryLocalInterface instanceof irh) {
                        ebfVar = (irh) queryLocalInterface;
                    } else {
                        ebfVar = new ebf(b, "com.google.mlkit.vision.segmentation.subject.aidls.ISubjectSegmenterCreator", (byte) 8);
                    }
                }
                v68 v68Var = new v68(this.d);
                this.e.getClass();
                fyb fybVar = this.e;
                erhVar = ((grh) ebfVar).Z(v68Var, new orh(false, fybVar.a, fybVar.b, false, fybVar.c));
                this.s = erhVar;
            }
            try {
                erhVar.getClass();
                Parcel obtain = Parcel.obtain();
                obtain.writeInterfaceToken(erhVar.c);
                erhVar.V(obtain, 1);
                v(ghh.NO_ERROR, elapsedRealtime);
            } catch (RemoteException e2) {
                v(ghh.OPTIONAL_MODULE_INIT_ERROR, elapsedRealtime);
                throw new cu7("Failed to init module subject segmenter", e2);
            }
        } catch (Exception e3) {
            v(ghh.OPTIONAL_MODULE_CREATE_ERROR, elapsedRealtime);
            throw new cu7("Failed to load subject segmentation module", e3);
        }
    }

    @Override
    public final synchronized void l() {
        try {
            erh erhVar = this.s;
            if (erhVar != null) {
                Parcel obtain = Parcel.obtain();
                obtain.writeInterfaceToken(erhVar.c);
                erhVar.V(obtain, 2);
            }
            this.s = null;
        } catch (RemoteException unused) {
            Log.e("SubjectSegmenterTask", "Failed to release subject segmenter");
            this.s = null;
        }
        this.n = true;
        lqh lqhVar = this.f;
        jhh jhhVar = jhh.ON_DEVICE_SUBJECT_SEGMENTATION_CLOSE;
        lqhVar.getClass();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (lqhVar.d(jhhVar, elapsedRealtime)) {
            lqhVar.i.put(jhhVar, Long.valueOf(elapsedRealtime));
            r1e r1eVar = new r1e((byte) 4);
            r1eVar.d = pgh.TYPE_THIN;
            kuf.a(1, new cg1(lqhVar, new rz(r1eVar, 0), jhhVar, lqhVar.c(), (byte) 5));
        }
    }

    @Override
    public final Object u(p26 p26Var) {
        dyb dybVar;
        synchronized (this) {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            erh erhVar = this.s;
            g4h.h(erhVar);
            yqh yqhVar = new yqh(-1, p26Var.b, p26Var.c, SystemClock.elapsedRealtime(), mbg.a(p26Var.d));
            Bitmap bitmap = p26Var.a;
            g4h.h(bitmap);
            try {
                mrh Z = erhVar.Z(new v68(bitmap), yqhVar);
                ArrayList arrayList = new ArrayList();
                if (this.e.b) {
                    ArrayList arrayList2 = Z.a;
                    int size = arrayList2.size();
                    int i = 0;
                    while (i < size) {
                        Object obj = arrayList2.get(i);
                        i++;
                        krh krhVar = (krh) obj;
                        float[] fArr = krhVar.a;
                        if (fArr != null) {
                            FloatBuffer allocate = FloatBuffer.allocate(fArr.length);
                            allocate.put(fArr);
                            allocate.rewind();
                        }
                        arrayList.add(new cyb(krhVar.b, krhVar.c, krhVar.d, krhVar.e, krhVar.f));
                    }
                }
                w(ghh.NO_ERROR, elapsedRealtime, this.n, p26Var, Z);
                this.n = false;
                float[] fArr2 = Z.b;
                if (fArr2 != null) {
                    FloatBuffer allocate2 = FloatBuffer.allocate(fArr2.length);
                    allocate2.put(fArr2);
                    allocate2.rewind();
                }
                dybVar = new dyb(arrayList);
            } catch (RemoteException e) {
                w(ghh.OPTIONAL_MODULE_INFERENCE_ERROR, elapsedRealtime, this.n, p26Var, null);
                throw new cu7("Failed to run thin subject segmenter.", e);
            }
        }
        return dybVar;
    }

    public final void v(ghh ghhVar, long j) {
        this.f.b(new c50(j, this, ghhVar), jhh.ON_DEVICE_SUBJECT_SEGMENTATION_LOAD);
    }

    public final void w(ghh ghhVar, long j, boolean z, p26 p26Var, mrh mrhVar) {
        long elapsedRealtime = SystemClock.elapsedRealtime() - j;
        this.f.b(new lpe(this, elapsedRealtime, ghhVar, z, p26Var, mrhVar), jhh.ON_DEVICE_SUBJECT_SEGMENTATION_INFERENCE);
        nof nofVar = new nof((byte) 10);
        nofVar.d = this.e.a();
        nofVar.b = ghhVar;
        nofVar.c = Boolean.valueOf(z);
        f4g f4gVar = new f4g(nofVar);
        jhh jhhVar = jhh.UNKNOWN_EVENT;
        kuf.a(1, new nfh(this.f, f4gVar, elapsedRealtime));
        long currentTimeMillis = System.currentTimeMillis();
        long j2 = currentTimeMillis - elapsedRealtime;
        l8b l8bVar = this.h;
        short s = ghhVar.a;
        synchronized (l8bVar) {
            long elapsedRealtime2 = SystemClock.elapsedRealtime();
            if (((AtomicLong) l8bVar.c).get() != -1 && elapsedRealtime2 - ((AtomicLong) l8bVar.c).get() <= 1800000) {
                return;
            }
            ((aj4) l8bVar.b).i(new vnd(0, Arrays.asList(new tt7(24336, s, 0, j2, currentTimeMillis, null, null, 0, -1)))).addOnFailureListener(new gl2(l8bVar, elapsedRealtime2, (byte) 15));
        }
    }
}
