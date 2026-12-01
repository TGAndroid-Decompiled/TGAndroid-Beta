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
public final class fxe extends wl6 {
    public static final ga4[] k = {hy7.c};
    public static final kpf l = kpf.c;
    public final Context d;
    public final hjb e;
    public final apf f;
    public final qob g;
    public boolean h = true;
    public boolean i;
    public tpf j;

    public fxe(vj7 vj7Var, hjb hjbVar, apf apfVar, qob qobVar) {
        x1f.i(vj7Var, "MlKitContext can not be null");
        x1f.i(hjbVar, "SubjectSegmenterOptions can not be null");
        this.d = vj7Var.b();
        this.e = hjbVar;
        this.f = apfVar;
        this.g = qobVar;
    }

    @Override
    public final synchronized void b() {
        IInterface o9dVar;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        boolean z = false;
        try {
            z = ((hk7) Tasks.await(new w25(this.d, nc4.p, vn.g, v25.c).f(new mff(k, (byte) 1)).addOnFailureListener(new Object()))).a;
        } catch (InterruptedException | ExecutionException e) {
            Log.e("OptionalModuleUtils", "Failed to complete the task of features availability check", e);
        }
        if (!z) {
            if (!this.i) {
                hy7.b(this.d, k);
                this.i = true;
            }
            f(vff.OPTIONAL_MODULE_NOT_AVAILABLE, elapsedRealtime);
            throw new wj7("Waiting for the subject segmentation optional module to be downloaded. Please wait.", 14);
        }
        try {
            tpf tpfVar = this.j;
            if (tpfVar == null) {
                IBinder b = du3.c(this.d, du3.b, "com.google.android.gms.mlkit_subject_segmentation").b("com.google.android.gms.mlkit.segmentation.subject.SubjectSegmenterCreator");
                int i = wpf.a;
                if (b == null) {
                    o9dVar = null;
                } else {
                    IInterface queryLocalInterface = b.queryLocalInterface("com.google.mlkit.vision.segmentation.subject.aidls.ISubjectSegmenterCreator");
                    if (queryLocalInterface instanceof xpf) {
                        o9dVar = (xpf) queryLocalInterface;
                    } else {
                        o9dVar = new o9d(b, "com.google.mlkit.vision.segmentation.subject.aidls.ISubjectSegmenterCreator", (byte) 8);
                    }
                }
                jv7 jv7Var = new jv7(this.d);
                this.e.getClass();
                hjb hjbVar = this.e;
                tpfVar = ((vpf) o9dVar).Z(jv7Var, new dqf(false, hjbVar.a, hjbVar.b, false, hjbVar.c));
                this.j = tpfVar;
            }
            try {
                tpfVar.getClass();
                Parcel obtain = Parcel.obtain();
                obtain.writeInterfaceToken(tpfVar.c);
                tpfVar.V(obtain, 1);
                f(vff.NO_ERROR, elapsedRealtime);
            } catch (RemoteException e2) {
                f(vff.OPTIONAL_MODULE_INIT_ERROR, elapsedRealtime);
                throw new wj7("Failed to init module subject segmenter", e2);
            }
        } catch (Exception e3) {
            f(vff.OPTIONAL_MODULE_CREATE_ERROR, elapsedRealtime);
            throw new wj7("Failed to load subject segmentation module", e3);
        }
    }

    @Override
    public final synchronized void c() {
        try {
            tpf tpfVar = this.j;
            if (tpfVar != null) {
                Parcel obtain = Parcel.obtain();
                obtain.writeInterfaceToken(tpfVar.c);
                tpfVar.V(obtain, 2);
            }
            this.j = null;
        } catch (RemoteException unused) {
            Log.e("SubjectSegmenterTask", "Failed to release subject segmenter");
            this.j = null;
        }
        this.h = true;
        apf apfVar = this.f;
        yff yffVar = yff.ON_DEVICE_SUBJECT_SEGMENTATION_CLOSE;
        apfVar.getClass();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (apfVar.d(yffVar, elapsedRealtime)) {
            apfVar.i.put(yffVar, Long.valueOf(elapsedRealtime));
            ?? obj = new Object();
            obj.c = eff.TYPE_THIN;
            psb.c(1, new rd1(apfVar, new px((df4) obj, 0), yffVar, apfVar.c(), (byte) 5));
        }
    }

    @Override
    public final Object e(it5 it5Var) {
        fjb fjbVar;
        synchronized (this) {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            tpf tpfVar = this.j;
            x1f.h(tpfVar);
            npf npfVar = new npf(-1, it5Var.b, it5Var.c, SystemClock.elapsedRealtime(), q2e.a(it5Var.d));
            Bitmap bitmap = it5Var.a;
            x1f.h(bitmap);
            try {
                bqf Z = tpfVar.Z(new jv7(bitmap), npfVar);
                ArrayList arrayList = new ArrayList();
                if (this.e.b) {
                    ArrayList arrayList2 = Z.a;
                    int size = arrayList2.size();
                    int i = 0;
                    while (i < size) {
                        Object obj = arrayList2.get(i);
                        i++;
                        zpf zpfVar = (zpf) obj;
                        float[] fArr = zpfVar.a;
                        if (fArr != null) {
                            FloatBuffer allocate = FloatBuffer.allocate(fArr.length);
                            allocate.put(fArr);
                            allocate.rewind();
                        }
                        arrayList.add(new ejb(zpfVar.b, zpfVar.c, zpfVar.d, zpfVar.e, zpfVar.f));
                    }
                }
                g(vff.NO_ERROR, elapsedRealtime, this.h, it5Var, Z);
                this.h = false;
                float[] fArr2 = Z.b;
                if (fArr2 != null) {
                    FloatBuffer allocate2 = FloatBuffer.allocate(fArr2.length);
                    allocate2.put(fArr2);
                    allocate2.rewind();
                }
                fjbVar = new fjb(arrayList);
            } catch (RemoteException e) {
                g(vff.OPTIONAL_MODULE_INFERENCE_ERROR, elapsedRealtime, this.h, it5Var, null);
                throw new wj7("Failed to run thin subject segmenter.", e);
            }
        }
        return fjbVar;
    }

    public final void f(vff vffVar, long j) {
        this.f.b(new w20(j, this, vffVar), yff.ON_DEVICE_SUBJECT_SEGMENTATION_LOAD);
    }

    public final void g(vff vffVar, long j, boolean z, it5 it5Var, bqf bqfVar) {
        long elapsedRealtime = SystemClock.elapsedRealtime() - j;
        this.f.b(new ioc(this, elapsedRealtime, vffVar, z, it5Var, bqfVar), yff.ON_DEVICE_SUBJECT_SEGMENTATION_INFERENCE);
        nxd nxdVar = new nxd((byte) 4);
        nxdVar.d = this.e.a();
        nxdVar.b = vffVar;
        nxdVar.c = Boolean.valueOf(z);
        r2e r2eVar = new r2e(nxdVar);
        yff yffVar = yff.UNKNOWN_EVENT;
        psb.c(1, new cef(this.f, r2eVar, elapsedRealtime));
        long currentTimeMillis = System.currentTimeMillis();
        long j2 = currentTimeMillis - elapsedRealtime;
        qob qobVar = this.g;
        short s = vffVar.a;
        synchronized (qobVar) {
            long elapsedRealtime2 = SystemClock.elapsedRealtime();
            if (((AtomicLong) qobVar.c).get() != -1 && elapsedRealtime2 - ((AtomicLong) qobVar.c).get() <= 1800000) {
                return;
            }
            ((nc4) qobVar.b).i(new npb(0, Arrays.asList(new nj7(24336, s, 0, j2, currentTimeMillis, null, null, 0, -1)))).addOnFailureListener(new bi2(qobVar, elapsedRealtime2, (byte) 12));
        }
    }
}
