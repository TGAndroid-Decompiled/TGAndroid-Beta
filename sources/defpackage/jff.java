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
public final class jff extends dw6 {
    public static final pg4[] w = {pa8.c};
    public static final ho2 x = ho2.c;
    public final Context d;
    public final lyb e;
    public final e7g f;
    public final s8b h;
    public boolean n;
    public boolean r;
    public x7g s;

    public jff(fu7 fu7Var, lyb lybVar, e7g e7gVar, s8b s8bVar) {
        super((byte) 1);
        this.n = true;
        zkf.i(fu7Var, "MlKitContext can not be null");
        zkf.i(lybVar, "SubjectSegmenterOptions can not be null");
        this.d = fu7Var.b();
        this.e = lybVar;
        this.f = e7gVar;
        this.h = s8bVar;
    }

    @Override
    public final synchronized void h() {
        IInterface yrdVar;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        boolean z = false;
        try {
            z = ((qu7) Tasks.await(new bc5(this.d, hj4.p, yp.g, ac5.c).f(new rxf(w, (byte) 1)).addOnFailureListener(new Object()))).a;
        } catch (InterruptedException | ExecutionException e) {
            Log.e("OptionalModuleUtils", "Failed to complete the task of features availability check", e);
        }
        if (!z) {
            if (!this.r) {
                pa8.b(this.d, w);
                this.r = true;
            }
            v(ayf.OPTIONAL_MODULE_NOT_AVAILABLE, elapsedRealtime);
            throw new gu7("Waiting for the subject segmentation optional module to be downloaded. Please wait.", 14);
        }
        try {
            x7g x7gVar = this.s;
            if (x7gVar == null) {
                IBinder b = rz3.c(this.d, rz3.b, "com.google.android.gms.mlkit_subject_segmentation").b("com.google.android.gms.mlkit.segmentation.subject.SubjectSegmenterCreator");
                int i = a8g.a;
                if (b == null) {
                    yrdVar = null;
                } else {
                    IInterface queryLocalInterface = b.queryLocalInterface("com.google.mlkit.vision.segmentation.subject.aidls.ISubjectSegmenterCreator");
                    if (queryLocalInterface instanceof b8g) {
                        yrdVar = (b8g) queryLocalInterface;
                    } else {
                        yrdVar = new yrd(b, "com.google.mlkit.vision.segmentation.subject.aidls.ISubjectSegmenterCreator", (byte) 8);
                    }
                }
                a78 a78Var = new a78(this.d);
                this.e.getClass();
                lyb lybVar = this.e;
                x7gVar = ((z7g) yrdVar).Z(a78Var, new h8g(false, lybVar.a, lybVar.b, false, lybVar.c));
                this.s = x7gVar;
            }
            try {
                x7gVar.getClass();
                Parcel obtain = Parcel.obtain();
                obtain.writeInterfaceToken(x7gVar.c);
                x7gVar.V(obtain, 1);
                v(ayf.NO_ERROR, elapsedRealtime);
            } catch (RemoteException e2) {
                v(ayf.OPTIONAL_MODULE_INIT_ERROR, elapsedRealtime);
                throw new gu7("Failed to init module subject segmenter", e2);
            }
        } catch (Exception e3) {
            v(ayf.OPTIONAL_MODULE_CREATE_ERROR, elapsedRealtime);
            throw new gu7("Failed to load subject segmentation module", e3);
        }
    }

    @Override
    public final synchronized void l() {
        try {
            x7g x7gVar = this.s;
            if (x7gVar != null) {
                Parcel obtain = Parcel.obtain();
                obtain.writeInterfaceToken(x7gVar.c);
                x7gVar.V(obtain, 2);
            }
            this.s = null;
        } catch (RemoteException unused) {
            Log.e("SubjectSegmenterTask", "Failed to release subject segmenter");
            this.s = null;
        }
        this.n = true;
        e7g e7gVar = this.f;
        dyf dyfVar = dyf.ON_DEVICE_SUBJECT_SEGMENTATION_CLOSE;
        e7gVar.getClass();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (e7gVar.d(dyfVar, elapsedRealtime)) {
            e7gVar.i.put(dyfVar, Long.valueOf(elapsedRealtime));
            oic oicVar = new oic((byte) 4);
            oicVar.d = jxf.TYPE_THIN;
            ide.a(1, new ig1(e7gVar, new tz(oicVar, 0), dyfVar, e7gVar.c(), (byte) 5));
        }
    }

    @Override
    public final Object u(x26 x26Var) {
        jyb jybVar;
        synchronized (this) {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            x7g x7gVar = this.s;
            zkf.h(x7gVar);
            r7g r7gVar = new r7g(-1, x26Var.b, x26Var.c, SystemClock.elapsedRealtime(), ane.a(x26Var.d));
            Bitmap bitmap = x26Var.a;
            zkf.h(bitmap);
            try {
                f8g Z = x7gVar.Z(new a78(bitmap), r7gVar);
                ArrayList arrayList = new ArrayList();
                if (this.e.b) {
                    ArrayList arrayList2 = Z.a;
                    int size = arrayList2.size();
                    int i = 0;
                    while (i < size) {
                        Object obj = arrayList2.get(i);
                        i++;
                        d8g d8gVar = (d8g) obj;
                        float[] fArr = d8gVar.a;
                        if (fArr != null) {
                            FloatBuffer allocate = FloatBuffer.allocate(fArr.length);
                            allocate.put(fArr);
                            allocate.rewind();
                        }
                        arrayList.add(new iyb(d8gVar.b, d8gVar.c, d8gVar.d, d8gVar.e, d8gVar.f));
                    }
                }
                w(ayf.NO_ERROR, elapsedRealtime, this.n, x26Var, Z);
                this.n = false;
                float[] fArr2 = Z.b;
                if (fArr2 != null) {
                    FloatBuffer allocate2 = FloatBuffer.allocate(fArr2.length);
                    allocate2.put(fArr2);
                    allocate2.rewind();
                }
                jybVar = new jyb(arrayList);
            } catch (RemoteException e) {
                w(ayf.OPTIONAL_MODULE_INFERENCE_ERROR, elapsedRealtime, this.n, x26Var, null);
                throw new gu7("Failed to run thin subject segmenter.", e);
            }
        }
        return jybVar;
    }

    public final void v(ayf ayfVar, long j) {
        this.f.b(new e50(j, this, ayfVar), dyf.ON_DEVICE_SUBJECT_SEGMENTATION_LOAD);
    }

    public final void w(ayf ayfVar, long j, boolean z, x26 x26Var, f8g f8gVar) {
        long elapsedRealtime = SystemClock.elapsedRealtime() - j;
        this.f.b(new f6d(this, elapsedRealtime, ayfVar, z, x26Var, f8gVar), dyf.ON_DEVICE_SUBJECT_SEGMENTATION_INFERENCE);
        g5e g5eVar = new g5e((byte) 10);
        g5eVar.d = this.e.a();
        g5eVar.b = ayfVar;
        g5eVar.c = Boolean.valueOf(z);
        zke zkeVar = new zke(g5eVar);
        dyf dyfVar = dyf.UNKNOWN_EVENT;
        ide.a(1, new hwf(this.f, zkeVar, elapsedRealtime));
        long currentTimeMillis = System.currentTimeMillis();
        long j2 = currentTimeMillis - elapsedRealtime;
        s8b s8bVar = this.h;
        short s = ayfVar.a;
        synchronized (s8bVar) {
            long elapsedRealtime2 = SystemClock.elapsedRealtime();
            if (((AtomicLong) s8bVar.c).get() != -1 && elapsedRealtime2 - ((AtomicLong) s8bVar.c).get() <= 1800000) {
                return;
            }
            ((hj4) s8bVar.b).i(new q4c(0, Arrays.asList(new xt7(24336, s, 0, j2, currentTimeMillis, null, null, 0, -1)))).addOnFailureListener(new pl2(s8bVar, elapsedRealtime2, (byte) 15));
        }
    }
}
