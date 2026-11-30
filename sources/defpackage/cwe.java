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
public final class cwe extends zk6 {
    public static final l94[] k = {cx7.c};
    public static final hof l = hof.c;
    public final Context d;
    public final bib e;
    public final xnf f;
    public final ylc g;
    public boolean h = true;
    public boolean i;
    public qof j;

    public cwe(ui7 ui7Var, bib bibVar, xnf xnfVar, ylc ylcVar) {
        r0f.i(ui7Var, "MlKitContext can not be null");
        r0f.i(bibVar, "SubjectSegmenterOptions can not be null");
        this.d = ui7Var.b();
        this.e = bibVar;
        this.f = xnfVar;
        this.g = ylcVar;
    }

    @Override
    public final synchronized void b() {
        IInterface k8dVar;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        boolean z = false;
        try {
            z = ((gj7) Tasks.await(new y15(this.d, sb4.p, wn.g, x15.c).f(new jef(k, (byte) 1)).addOnFailureListener(new Object()))).a;
        } catch (InterruptedException | ExecutionException e) {
            Log.e("OptionalModuleUtils", "Failed to complete the task of features availability check", e);
        }
        if (!z) {
            if (!this.i) {
                cx7.b(this.d, k);
                this.i = true;
            }
            f(sef.OPTIONAL_MODULE_NOT_AVAILABLE, elapsedRealtime);
            throw new vi7("Waiting for the subject segmentation optional module to be downloaded. Please wait.", 14);
        }
        try {
            qof qofVar = this.j;
            if (qofVar == null) {
                IBinder b = jt3.c(this.d, jt3.b, "com.google.android.gms.mlkit_subject_segmentation").b("com.google.android.gms.mlkit.segmentation.subject.SubjectSegmenterCreator");
                int i = tof.a;
                if (b == null) {
                    k8dVar = null;
                } else {
                    IInterface queryLocalInterface = b.queryLocalInterface("com.google.mlkit.vision.segmentation.subject.aidls.ISubjectSegmenterCreator");
                    if (queryLocalInterface instanceof uof) {
                        k8dVar = (uof) queryLocalInterface;
                    } else {
                        k8dVar = new k8d(b, "com.google.mlkit.vision.segmentation.subject.aidls.ISubjectSegmenterCreator", (byte) 8);
                    }
                }
                eu7 eu7Var = new eu7(this.d);
                this.e.getClass();
                bib bibVar = this.e;
                qofVar = ((sof) k8dVar).Z(eu7Var, new apf(false, bibVar.a, bibVar.b, false, bibVar.c));
                this.j = qofVar;
            }
            try {
                qofVar.getClass();
                Parcel obtain = Parcel.obtain();
                obtain.writeInterfaceToken(qofVar.c);
                qofVar.V(obtain, 1);
                f(sef.NO_ERROR, elapsedRealtime);
            } catch (RemoteException e2) {
                f(sef.OPTIONAL_MODULE_INIT_ERROR, elapsedRealtime);
                throw new vi7("Failed to init module subject segmenter", e2);
            }
        } catch (Exception e3) {
            f(sef.OPTIONAL_MODULE_CREATE_ERROR, elapsedRealtime);
            throw new vi7("Failed to load subject segmentation module", e3);
        }
    }

    @Override
    public final synchronized void c() {
        try {
            qof qofVar = this.j;
            if (qofVar != null) {
                Parcel obtain = Parcel.obtain();
                obtain.writeInterfaceToken(qofVar.c);
                qofVar.V(obtain, 2);
            }
            this.j = null;
        } catch (RemoteException unused) {
            Log.e("SubjectSegmenterTask", "Failed to release subject segmenter");
            this.j = null;
        }
        this.h = true;
        xnf xnfVar = this.f;
        vef vefVar = vef.ON_DEVICE_SUBJECT_SEGMENTATION_CLOSE;
        xnfVar.getClass();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (xnfVar.d(vefVar, elapsedRealtime)) {
            xnfVar.i.put(vefVar, Long.valueOf(elapsedRealtime));
            ?? obj = new Object();
            obj.c = bef.TYPE_THIN;
            irb.c(1, new fd1(xnfVar, new qx((ie4) obj, 0), vefVar, xnfVar.c(), (byte) 4));
        }
    }

    @Override
    public final Object e(ms5 ms5Var) {
        zhb zhbVar;
        synchronized (this) {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            qof qofVar = this.j;
            r0f.h(qofVar);
            kof kofVar = new kof(-1, ms5Var.b, ms5Var.c, SystemClock.elapsedRealtime(), j1e.a(ms5Var.d));
            Bitmap bitmap = ms5Var.a;
            r0f.h(bitmap);
            try {
                yof Z = qofVar.Z(new eu7(bitmap), kofVar);
                ArrayList arrayList = new ArrayList();
                if (this.e.b) {
                    ArrayList arrayList2 = Z.a;
                    int size = arrayList2.size();
                    int i = 0;
                    while (i < size) {
                        Object obj = arrayList2.get(i);
                        i++;
                        wof wofVar = (wof) obj;
                        float[] fArr = wofVar.a;
                        if (fArr != null) {
                            FloatBuffer allocate = FloatBuffer.allocate(fArr.length);
                            allocate.put(fArr);
                            allocate.rewind();
                        }
                        arrayList.add(new yhb(wofVar.b, wofVar.c, wofVar.d, wofVar.e, wofVar.f));
                    }
                }
                g(sef.NO_ERROR, elapsedRealtime, this.h, ms5Var, Z);
                this.h = false;
                float[] fArr2 = Z.b;
                if (fArr2 != null) {
                    FloatBuffer allocate2 = FloatBuffer.allocate(fArr2.length);
                    allocate2.put(fArr2);
                    allocate2.rewind();
                }
                zhbVar = new zhb(arrayList);
            } catch (RemoteException e) {
                g(sef.OPTIONAL_MODULE_INFERENCE_ERROR, elapsedRealtime, this.h, ms5Var, null);
                throw new vi7("Failed to run thin subject segmenter.", e);
            }
        }
        return zhbVar;
    }

    public final void f(sef sefVar, long j) {
        this.f.b(new m20(j, this, sefVar), vef.ON_DEVICE_SUBJECT_SEGMENTATION_LOAD);
    }

    public final void g(sef sefVar, long j, boolean z, ms5 ms5Var, yof yofVar) {
        long elapsedRealtime = SystemClock.elapsedRealtime() - j;
        this.f.b(new anc(this, elapsedRealtime, sefVar, z, ms5Var, yofVar), vef.ON_DEVICE_SUBJECT_SEGMENTATION_INFERENCE);
        jwd jwdVar = new jwd((byte) 4);
        jwdVar.d = this.e.a();
        jwdVar.b = sefVar;
        jwdVar.c = Boolean.valueOf(z);
        o1e o1eVar = new o1e(jwdVar);
        vef vefVar = vef.UNKNOWN_EVENT;
        irb.c(1, new zcf(this.f, o1eVar, elapsedRealtime));
        long currentTimeMillis = System.currentTimeMillis();
        long j2 = currentTimeMillis - elapsedRealtime;
        ylc ylcVar = this.g;
        short s = sefVar.a;
        synchronized (ylcVar) {
            long elapsedRealtime2 = SystemClock.elapsedRealtime();
            if (((AtomicLong) ylcVar.c).get() != -1 && elapsedRealtime2 - ((AtomicLong) ylcVar.c).get() <= 1800000) {
                return;
            }
            ((sb4) ylcVar.b).i(new fob(0, Arrays.asList(new mi7(24336, s, 0, j2, currentTimeMillis, null, null, 0, -1)))).addOnFailureListener(new ih2(ylcVar, elapsedRealtime2, (byte) 11));
        }
    }
}
