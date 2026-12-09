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
public final class r0f extends no6 {
    public static final ib4[] w = {r18.c};
    public static final xsf x = xsf.c;
    public final Context d;
    public final rmb e;
    public final nsf f;
    public final vec h;
    public boolean n;
    public boolean r;
    public gtf s;

    public r0f(mm7 mm7Var, rmb rmbVar, nsf nsfVar, vec vecVar) {
        super((byte) 1);
        this.n = true;
        o5f.i(mm7Var, "MlKitContext can not be null");
        o5f.i(rmbVar, "SubjectSegmenterOptions can not be null");
        this.d = mm7Var.b();
        this.e = rmbVar;
        this.f = nsfVar;
        this.h = vecVar;
    }

    @Override
    public final synchronized void d() {
        IInterface addVar;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        boolean z = false;
        try {
            z = ((xm7) Tasks.await(new k55(this.d, ae4.p, wo.g, j55.c).f(new zif(w, (byte) 1)).addOnFailureListener(new Object()))).a;
        } catch (InterruptedException | ExecutionException e) {
            Log.e("OptionalModuleUtils", "Failed to complete the task of features availability check", e);
        }
        if (!z) {
            if (!this.r) {
                r18.b(this.d, w);
                this.r = true;
            }
            i(ijf.OPTIONAL_MODULE_NOT_AVAILABLE, elapsedRealtime);
            throw new nm7("Waiting for the subject segmentation optional module to be downloaded. Please wait.", 14);
        }
        try {
            gtf gtfVar = this.s;
            if (gtfVar == null) {
                IBinder b = hv3.c(this.d, hv3.b, "com.google.android.gms.mlkit_subject_segmentation").b("com.google.android.gms.mlkit.segmentation.subject.SubjectSegmenterCreator");
                int i = jtf.a;
                if (b == null) {
                    addVar = null;
                } else {
                    IInterface queryLocalInterface = b.queryLocalInterface("com.google.mlkit.vision.segmentation.subject.aidls.ISubjectSegmenterCreator");
                    if (queryLocalInterface instanceof ktf) {
                        addVar = (ktf) queryLocalInterface;
                    } else {
                        addVar = new add(b, "com.google.mlkit.vision.segmentation.subject.aidls.ISubjectSegmenterCreator", (byte) 8);
                    }
                }
                uy7 uy7Var = new uy7(this.d);
                this.e.getClass();
                rmb rmbVar = this.e;
                gtfVar = ((itf) addVar).Z(uy7Var, new qtf(false, rmbVar.a, rmbVar.b, false, rmbVar.c));
                this.s = gtfVar;
            }
            try {
                gtfVar.getClass();
                Parcel obtain = Parcel.obtain();
                obtain.writeInterfaceToken(gtfVar.c);
                gtfVar.V(obtain, 1);
                i(ijf.NO_ERROR, elapsedRealtime);
            } catch (RemoteException e2) {
                i(ijf.OPTIONAL_MODULE_INIT_ERROR, elapsedRealtime);
                throw new nm7("Failed to init module subject segmenter", e2);
            }
        } catch (Exception e3) {
            i(ijf.OPTIONAL_MODULE_CREATE_ERROR, elapsedRealtime);
            throw new nm7("Failed to load subject segmentation module", e3);
        }
    }

    @Override
    public final synchronized void e() {
        try {
            gtf gtfVar = this.s;
            if (gtfVar != null) {
                Parcel obtain = Parcel.obtain();
                obtain.writeInterfaceToken(gtfVar.c);
                gtfVar.V(obtain, 2);
            }
            this.s = null;
        } catch (RemoteException unused) {
            Log.e("SubjectSegmenterTask", "Failed to release subject segmenter");
            this.s = null;
        }
        this.n = true;
        nsf nsfVar = this.f;
        ljf ljfVar = ljf.ON_DEVICE_SUBJECT_SEGMENTATION_CLOSE;
        nsfVar.getClass();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (nsfVar.d(ljfVar, elapsedRealtime)) {
            nsfVar.i.put(ljfVar, Long.valueOf(elapsedRealtime));
            ?? obj = new Object();
            obj.c = rif.TYPE_THIN;
            kwb.c(1, new oe1(nsfVar, new oy((rg4) obj, 0), ljfVar, nsfVar.c(), (byte) 5));
        }
    }

    @Override
    public final Object h(wv5 wv5Var) {
        pmb pmbVar;
        synchronized (this) {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            gtf gtfVar = this.s;
            o5f.h(gtfVar);
            atf atfVar = new atf(-1, wv5Var.b, wv5Var.c, SystemClock.elapsedRealtime(), d6e.a(wv5Var.d));
            Bitmap bitmap = wv5Var.a;
            o5f.h(bitmap);
            try {
                otf Z = gtfVar.Z(new uy7(bitmap), atfVar);
                ArrayList arrayList = new ArrayList();
                if (this.e.b) {
                    ArrayList arrayList2 = Z.a;
                    int size = arrayList2.size();
                    int i = 0;
                    while (i < size) {
                        Object obj = arrayList2.get(i);
                        i++;
                        mtf mtfVar = (mtf) obj;
                        float[] fArr = mtfVar.a;
                        if (fArr != null) {
                            FloatBuffer allocate = FloatBuffer.allocate(fArr.length);
                            allocate.put(fArr);
                            allocate.rewind();
                        }
                        arrayList.add(new omb(mtfVar.b, mtfVar.c, mtfVar.d, mtfVar.e, mtfVar.f));
                    }
                }
                j(ijf.NO_ERROR, elapsedRealtime, this.n, wv5Var, Z);
                this.n = false;
                float[] fArr2 = Z.b;
                if (fArr2 != null) {
                    FloatBuffer allocate2 = FloatBuffer.allocate(fArr2.length);
                    allocate2.put(fArr2);
                    allocate2.rewind();
                }
                pmbVar = new pmb(arrayList);
            } catch (RemoteException e) {
                j(ijf.OPTIONAL_MODULE_INFERENCE_ERROR, elapsedRealtime, this.n, wv5Var, null);
                throw new nm7("Failed to run thin subject segmenter.", e);
            }
        }
        return pmbVar;
    }

    public final void i(ijf ijfVar, long j) {
        this.f.b(new u30(j, this, ijfVar), ljf.ON_DEVICE_SUBJECT_SEGMENTATION_LOAD);
    }

    public final void j(ijf ijfVar, long j, boolean z, wv5 wv5Var, otf otfVar) {
        long elapsedRealtime = SystemClock.elapsedRealtime() - j;
        this.f.b(new src(this, elapsedRealtime, ijfVar, z, wv5Var, otfVar), ljf.ON_DEVICE_SUBJECT_SEGMENTATION_INFERENCE);
        z0e z0eVar = new z0e((byte) 4);
        z0eVar.d = this.e.a();
        z0eVar.b = ijfVar;
        z0eVar.c = Boolean.valueOf(z);
        e6e e6eVar = new e6e(z0eVar);
        ljf ljfVar = ljf.UNKNOWN_EVENT;
        kwb.c(1, new qhf(this.f, e6eVar, elapsedRealtime));
        long currentTimeMillis = System.currentTimeMillis();
        long j2 = currentTimeMillis - elapsedRealtime;
        vec vecVar = this.h;
        short s = ijfVar.a;
        synchronized (vecVar) {
            long elapsedRealtime2 = SystemClock.elapsedRealtime();
            if (((AtomicLong) vecVar.c).get() != -1 && elapsedRealtime2 - ((AtomicLong) vecVar.c).get() <= 1800000) {
                return;
            }
            ((ae4) vecVar.b).i(new wsb(0, Arrays.asList(new em7(24336, s, 0, j2, currentTimeMillis, null, null, 0, -1)))).addOnFailureListener(new xi2(vecVar, elapsedRealtime2, (byte) 12));
        }
    }
}
