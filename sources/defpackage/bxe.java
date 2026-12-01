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
public final class bxe extends wl6 {
    public static final ga4[] k = {dy7.c};
    public static final gpf l = gpf.c;
    public final Context d;
    public final djb e;
    public final wof f;
    public final mob g;
    public boolean h = true;
    public boolean i;
    public ppf j;

    public bxe(uj7 uj7Var, djb djbVar, wof wofVar, mob mobVar) {
        t1f.i(uj7Var, "MlKitContext can not be null");
        t1f.i(djbVar, "SubjectSegmenterOptions can not be null");
        this.d = uj7Var.b();
        this.e = djbVar;
        this.f = wofVar;
        this.g = mobVar;
    }

    @Override
    public final synchronized void b() {
        IInterface k9dVar;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        boolean z = false;
        try {
            z = ((gk7) Tasks.await(new w25(this.d, nc4.p, vn.g, v25.c).f(new iff(k, (byte) 1)).addOnFailureListener(new Object()))).a;
        } catch (InterruptedException | ExecutionException e) {
            Log.e("OptionalModuleUtils", "Failed to complete the task of features availability check", e);
        }
        if (!z) {
            if (!this.i) {
                dy7.b(this.d, k);
                this.i = true;
            }
            f(rff.OPTIONAL_MODULE_NOT_AVAILABLE, elapsedRealtime);
            throw new vj7("Waiting for the subject segmentation optional module to be downloaded. Please wait.", 14);
        }
        try {
            ppf ppfVar = this.j;
            if (ppfVar == null) {
                IBinder b = du3.c(this.d, du3.b, "com.google.android.gms.mlkit_subject_segmentation").b("com.google.android.gms.mlkit.segmentation.subject.SubjectSegmenterCreator");
                int i = spf.a;
                if (b == null) {
                    k9dVar = null;
                } else {
                    IInterface queryLocalInterface = b.queryLocalInterface("com.google.mlkit.vision.segmentation.subject.aidls.ISubjectSegmenterCreator");
                    if (queryLocalInterface instanceof tpf) {
                        k9dVar = (tpf) queryLocalInterface;
                    } else {
                        k9dVar = new k9d(b, "com.google.mlkit.vision.segmentation.subject.aidls.ISubjectSegmenterCreator", (byte) 8);
                    }
                }
                fv7 fv7Var = new fv7(this.d);
                this.e.getClass();
                djb djbVar = this.e;
                ppfVar = ((rpf) k9dVar).Z(fv7Var, new zpf(false, djbVar.a, djbVar.b, false, djbVar.c));
                this.j = ppfVar;
            }
            try {
                ppfVar.getClass();
                Parcel obtain = Parcel.obtain();
                obtain.writeInterfaceToken(ppfVar.c);
                ppfVar.V(obtain, 1);
                f(rff.NO_ERROR, elapsedRealtime);
            } catch (RemoteException e2) {
                f(rff.OPTIONAL_MODULE_INIT_ERROR, elapsedRealtime);
                throw new vj7("Failed to init module subject segmenter", e2);
            }
        } catch (Exception e3) {
            f(rff.OPTIONAL_MODULE_CREATE_ERROR, elapsedRealtime);
            throw new vj7("Failed to load subject segmentation module", e3);
        }
    }

    @Override
    public final synchronized void c() {
        try {
            ppf ppfVar = this.j;
            if (ppfVar != null) {
                Parcel obtain = Parcel.obtain();
                obtain.writeInterfaceToken(ppfVar.c);
                ppfVar.V(obtain, 2);
            }
            this.j = null;
        } catch (RemoteException unused) {
            Log.e("SubjectSegmenterTask", "Failed to release subject segmenter");
            this.j = null;
        }
        this.h = true;
        wof wofVar = this.f;
        uff uffVar = uff.ON_DEVICE_SUBJECT_SEGMENTATION_CLOSE;
        wofVar.getClass();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (wofVar.d(uffVar, elapsedRealtime)) {
            wofVar.i.put(uffVar, Long.valueOf(elapsedRealtime));
            ?? obj = new Object();
            obj.c = aff.TYPE_THIN;
            ksb.c(1, new rd1(wofVar, new px((df4) obj, 0), uffVar, wofVar.c(), (byte) 5));
        }
    }

    @Override
    public final Object e(it5 it5Var) {
        bjb bjbVar;
        synchronized (this) {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            ppf ppfVar = this.j;
            t1f.h(ppfVar);
            jpf jpfVar = new jpf(-1, it5Var.b, it5Var.c, SystemClock.elapsedRealtime(), m2e.a(it5Var.d));
            Bitmap bitmap = it5Var.a;
            t1f.h(bitmap);
            try {
                xpf Z = ppfVar.Z(new fv7(bitmap), jpfVar);
                ArrayList arrayList = new ArrayList();
                if (this.e.b) {
                    ArrayList arrayList2 = Z.a;
                    int size = arrayList2.size();
                    int i = 0;
                    while (i < size) {
                        Object obj = arrayList2.get(i);
                        i++;
                        vpf vpfVar = (vpf) obj;
                        float[] fArr = vpfVar.a;
                        if (fArr != null) {
                            FloatBuffer allocate = FloatBuffer.allocate(fArr.length);
                            allocate.put(fArr);
                            allocate.rewind();
                        }
                        arrayList.add(new ajb(vpfVar.b, vpfVar.c, vpfVar.d, vpfVar.e, vpfVar.f));
                    }
                }
                g(rff.NO_ERROR, elapsedRealtime, this.h, it5Var, Z);
                this.h = false;
                float[] fArr2 = Z.b;
                if (fArr2 != null) {
                    FloatBuffer allocate2 = FloatBuffer.allocate(fArr2.length);
                    allocate2.put(fArr2);
                    allocate2.rewind();
                }
                bjbVar = new bjb(arrayList);
            } catch (RemoteException e) {
                g(rff.OPTIONAL_MODULE_INFERENCE_ERROR, elapsedRealtime, this.h, it5Var, null);
                throw new vj7("Failed to run thin subject segmenter.", e);
            }
        }
        return bjbVar;
    }

    public final void f(rff rffVar, long j) {
        this.f.b(new w20(j, this, rffVar), uff.ON_DEVICE_SUBJECT_SEGMENTATION_LOAD);
    }

    public final void g(rff rffVar, long j, boolean z, it5 it5Var, xpf xpfVar) {
        long elapsedRealtime = SystemClock.elapsedRealtime() - j;
        this.f.b(new boc(this, elapsedRealtime, rffVar, z, it5Var, xpfVar), uff.ON_DEVICE_SUBJECT_SEGMENTATION_INFERENCE);
        jxd jxdVar = new jxd((byte) 4);
        jxdVar.d = this.e.a();
        jxdVar.b = rffVar;
        jxdVar.c = Boolean.valueOf(z);
        n2e n2eVar = new n2e(jxdVar);
        uff uffVar = uff.UNKNOWN_EVENT;
        ksb.c(1, new ydf(this.f, n2eVar, elapsedRealtime));
        long currentTimeMillis = System.currentTimeMillis();
        long j2 = currentTimeMillis - elapsedRealtime;
        mob mobVar = this.g;
        short s = rffVar.a;
        synchronized (mobVar) {
            long elapsedRealtime2 = SystemClock.elapsedRealtime();
            if (((AtomicLong) mobVar.c).get() != -1 && elapsedRealtime2 - ((AtomicLong) mobVar.c).get() <= 1800000) {
                return;
            }
            ((nc4) mobVar.b).i(new ipb(0, Arrays.asList(new mj7(24336, s, 0, j2, currentTimeMillis, null, null, 0, -1)))).addOnFailureListener(new bi2(mobVar, elapsedRealtime2, (byte) 12));
        }
    }
}
