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
public final class e0i extends sm6 {
    public static final sa4[] w = {b08.c};
    public static final yj2 x = yj2.c;
    public final Context d;
    public final ghb e;
    public final xri f;
    public final mqg h;
    public boolean n;
    public boolean r;
    public qsi s;

    public e0i(xj7 xj7Var, ghb ghbVar, xri xriVar, mqg mqgVar) {
        super((byte) 1);
        this.n = true;
        z6i.i(xj7Var, "MlKitContext can not be null");
        z6i.i(ghbVar, "SubjectSegmenterOptions can not be null");
        this.d = xj7Var.b();
        this.e = ghbVar;
        this.f = xriVar;
        this.h = mqgVar;
    }

    @Override
    public final synchronized void h() {
        IInterface ycgVar;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        boolean z = false;
        try {
            z = ((ik7) Tasks.await(new z45(this.d, fd4.p, lp.g, y45.c).f(new lii(w, (byte) 1)).addOnFailureListener(new Object()))).a;
        } catch (InterruptedException | ExecutionException e) {
            Log.e("OptionalModuleUtils", "Failed to complete the task of features availability check", e);
        }
        if (!z) {
            if (!this.r) {
                b08.b(this.d, w);
                this.r = true;
            }
            v(uii.OPTIONAL_MODULE_NOT_AVAILABLE, elapsedRealtime);
            throw new yj7("Waiting for the subject segmentation optional module to be downloaded. Please wait.", 14);
        }
        try {
            qsi qsiVar = this.s;
            if (qsiVar == null) {
                IBinder b = vu3.c(this.d, vu3.b, "com.google.android.gms.mlkit_subject_segmentation").b("com.google.android.gms.mlkit.segmentation.subject.SubjectSegmenterCreator");
                int i = tsi.a;
                if (b == null) {
                    ycgVar = null;
                } else {
                    IInterface queryLocalInterface = b.queryLocalInterface("com.google.mlkit.vision.segmentation.subject.aidls.ISubjectSegmenterCreator");
                    if (queryLocalInterface instanceof usi) {
                        ycgVar = (usi) queryLocalInterface;
                    } else {
                        ycgVar = new ycg(b, "com.google.mlkit.vision.segmentation.subject.aidls.ISubjectSegmenterCreator", (byte) 8);
                    }
                }
                nw7 nw7Var = new nw7(this.d);
                this.e.getClass();
                ghb ghbVar = this.e;
                qsiVar = ((ssi) ycgVar).Z(nw7Var, new ati(false, ghbVar.a, ghbVar.b, false, ghbVar.c));
                this.s = qsiVar;
            }
            try {
                qsiVar.getClass();
                Parcel obtain = Parcel.obtain();
                obtain.writeInterfaceToken(qsiVar.c);
                qsiVar.V(obtain, 1);
                v(uii.NO_ERROR, elapsedRealtime);
            } catch (RemoteException e2) {
                v(uii.OPTIONAL_MODULE_INIT_ERROR, elapsedRealtime);
                throw new yj7("Failed to init module subject segmenter", e2);
            }
        } catch (Exception e3) {
            v(uii.OPTIONAL_MODULE_CREATE_ERROR, elapsedRealtime);
            throw new yj7("Failed to load subject segmentation module", e3);
        }
    }

    @Override
    public final synchronized void l() {
        try {
            qsi qsiVar = this.s;
            if (qsiVar != null) {
                Parcel obtain = Parcel.obtain();
                obtain.writeInterfaceToken(qsiVar.c);
                qsiVar.V(obtain, 2);
            }
            this.s = null;
        } catch (RemoteException unused) {
            Log.e("SubjectSegmenterTask", "Failed to release subject segmenter");
            this.s = null;
        }
        this.n = true;
        xri xriVar = this.f;
        xii xiiVar = xii.ON_DEVICE_SUBJECT_SEGMENTATION_CLOSE;
        xriVar.getClass();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (xriVar.d(xiiVar, elapsedRealtime)) {
            xriVar.i.put(xiiVar, Long.valueOf(elapsedRealtime));
            o4f o4fVar = new o4f((byte) 4);
            o4fVar.d = dii.TYPE_THIN;
            emg.a(1, new fe1(xriVar, new yy(o4fVar, 0), xiiVar, xriVar.c(), (byte) 5));
        }
    }

    @Override
    public final Object u(rt5 rt5Var) {
        ehb ehbVar;
        synchronized (this) {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            qsi qsiVar = this.s;
            z6i.h(qsiVar);
            ksi ksiVar = new ksi(-1, rt5Var.b, rt5Var.c, SystemClock.elapsedRealtime(), aoh.a(rt5Var.d));
            Bitmap bitmap = rt5Var.a;
            z6i.h(bitmap);
            try {
                ysi Z = qsiVar.Z(new nw7(bitmap), ksiVar);
                ArrayList arrayList = new ArrayList();
                if (this.e.b) {
                    ArrayList arrayList2 = Z.a;
                    int size = arrayList2.size();
                    int i = 0;
                    while (i < size) {
                        Object obj = arrayList2.get(i);
                        i++;
                        wsi wsiVar = (wsi) obj;
                        float[] fArr = wsiVar.a;
                        if (fArr != null) {
                            FloatBuffer allocate = FloatBuffer.allocate(fArr.length);
                            allocate.put(fArr);
                            allocate.rewind();
                        }
                        arrayList.add(new dhb(wsiVar.b, wsiVar.c, wsiVar.d, wsiVar.e, wsiVar.f));
                    }
                }
                w(uii.NO_ERROR, elapsedRealtime, this.n, rt5Var, Z);
                this.n = false;
                float[] fArr2 = Z.b;
                if (fArr2 != null) {
                    FloatBuffer allocate2 = FloatBuffer.allocate(fArr2.length);
                    allocate2.put(fArr2);
                    allocate2.rewind();
                }
                ehbVar = new ehb(arrayList);
            } catch (RemoteException e) {
                w(uii.OPTIONAL_MODULE_INFERENCE_ERROR, elapsedRealtime, this.n, rt5Var, null);
                throw new yj7("Failed to run thin subject segmenter.", e);
            }
        }
        return ehbVar;
    }

    public final void v(uii uiiVar, long j) {
        this.f.b(new i40(j, this, uiiVar), xii.ON_DEVICE_SUBJECT_SEGMENTATION_LOAD);
    }

    public final void w(uii uiiVar, long j, boolean z, rt5 rt5Var, ysi ysiVar) {
        long elapsedRealtime = SystemClock.elapsedRealtime() - j;
        this.f.b(new asf(this, elapsedRealtime, uiiVar, z, rt5Var, ysiVar), xii.ON_DEVICE_SUBJECT_SEGMENTATION_INFERENCE);
        qqf qqfVar = new qqf((byte) 20);
        qqfVar.d = this.e.a();
        qqfVar.b = uiiVar;
        qqfVar.c = Boolean.valueOf(z);
        v5h v5hVar = new v5h(qqfVar);
        xii xiiVar = xii.UNKNOWN_EVENT;
        emg.a(1, new bhi(this.f, v5hVar, elapsedRealtime));
        long currentTimeMillis = System.currentTimeMillis();
        long j2 = currentTimeMillis - elapsedRealtime;
        mqg mqgVar = this.h;
        short s = uiiVar.a;
        synchronized (mqgVar) {
            long elapsedRealtime2 = SystemClock.elapsedRealtime();
            if (((AtomicLong) mqgVar.b).get() != -1 && elapsedRealtime2 - ((AtomicLong) mqgVar.b).get() <= 1800000) {
                return;
            }
            ((fd4) mqgVar.a).i(new fre(0, Arrays.asList(new pj7(24336, s, 0, j2, currentTimeMillis, null, null, 0, -1)))).addOnFailureListener(new hh2(mqgVar, elapsedRealtime2, (byte) 15));
        }
    }
}
