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
public final class jue extends vj6 {
    public static final j94[] k = {vv7.c};
    public static final pmf l = pmf.c;
    public final Context d;
    public final ugb e;
    public final fmf f;
    public final qkc g;
    public boolean h = true;
    public boolean i;
    public ymf j;

    public jue(rh7 rh7Var, ugb ugbVar, fmf fmfVar, qkc qkcVar) {
        vye.i(rh7Var, "MlKitContext can not be null");
        vye.i(ugbVar, "SubjectSegmenterOptions can not be null");
        this.d = rh7Var.b();
        this.e = ugbVar;
        this.f = fmfVar;
        this.g = qkcVar;
    }

    @Override
    public final synchronized void b() {
        IInterface s6dVar;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        boolean z = false;
        try {
            z = ((di7) Tasks.await(new e15(this.d, mb4.p, vn.g, d15.c).f(new rcf(k, (byte) 1)).addOnFailureListener(new Object()))).a;
        } catch (InterruptedException | ExecutionException e) {
            Log.e("OptionalModuleUtils", "Failed to complete the task of features availability check", e);
        }
        if (!z) {
            if (!this.i) {
                vv7.b(this.d, k);
                this.i = true;
            }
            f(adf.OPTIONAL_MODULE_NOT_AVAILABLE, elapsedRealtime);
            throw new sh7("Waiting for the subject segmentation optional module to be downloaded. Please wait.", 14);
        }
        try {
            ymf ymfVar = this.j;
            if (ymfVar == null) {
                IBinder b = ft3.c(this.d, ft3.b, "com.google.android.gms.mlkit_subject_segmentation").b("com.google.android.gms.mlkit.segmentation.subject.SubjectSegmenterCreator");
                int i = bnf.a;
                if (b == null) {
                    s6dVar = null;
                } else {
                    IInterface queryLocalInterface = b.queryLocalInterface("com.google.mlkit.vision.segmentation.subject.aidls.ISubjectSegmenterCreator");
                    if (queryLocalInterface instanceof cnf) {
                        s6dVar = (cnf) queryLocalInterface;
                    } else {
                        s6dVar = new s6d(b, "com.google.mlkit.vision.segmentation.subject.aidls.ISubjectSegmenterCreator", (byte) 8);
                    }
                }
                ws7 ws7Var = new ws7(this.d);
                this.e.getClass();
                ugb ugbVar = this.e;
                ymfVar = ((anf) s6dVar).Z(ws7Var, new inf(false, ugbVar.a, ugbVar.b, false, ugbVar.c));
                this.j = ymfVar;
            }
            try {
                ymfVar.getClass();
                Parcel obtain = Parcel.obtain();
                obtain.writeInterfaceToken(ymfVar.c);
                ymfVar.V(obtain, 1);
                f(adf.NO_ERROR, elapsedRealtime);
            } catch (RemoteException e2) {
                f(adf.OPTIONAL_MODULE_INIT_ERROR, elapsedRealtime);
                throw new sh7("Failed to init module subject segmenter", e2);
            }
        } catch (Exception e3) {
            f(adf.OPTIONAL_MODULE_CREATE_ERROR, elapsedRealtime);
            throw new sh7("Failed to load subject segmentation module", e3);
        }
    }

    @Override
    public final synchronized void c() {
        try {
            ymf ymfVar = this.j;
            if (ymfVar != null) {
                Parcel obtain = Parcel.obtain();
                obtain.writeInterfaceToken(ymfVar.c);
                ymfVar.V(obtain, 2);
            }
            this.j = null;
        } catch (RemoteException unused) {
            Log.e("SubjectSegmenterTask", "Failed to release subject segmenter");
            this.j = null;
        }
        this.h = true;
        fmf fmfVar = this.f;
        ddf ddfVar = ddf.ON_DEVICE_SUBJECT_SEGMENTATION_CLOSE;
        fmfVar.getClass();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (fmfVar.d(ddfVar, elapsedRealtime)) {
            fmfVar.i.put(ddfVar, Long.valueOf(elapsedRealtime));
            ?? obj = new Object();
            obj.c = jcf.TYPE_THIN;
            mqb.c(1, new fd1(fmfVar, new qx((f0c) obj, 0), ddfVar, fmfVar.c(), (byte) 4));
        }
    }

    @Override
    public final Object e(ir5 ir5Var) {
        sgb sgbVar;
        synchronized (this) {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            ymf ymfVar = this.j;
            vye.h(ymfVar);
            smf smfVar = new smf(-1, ir5Var.b, ir5Var.c, SystemClock.elapsedRealtime(), izd.a(ir5Var.d));
            Bitmap bitmap = ir5Var.a;
            vye.h(bitmap);
            try {
                gnf Z = ymfVar.Z(new ws7(bitmap), smfVar);
                ArrayList arrayList = new ArrayList();
                if (this.e.b) {
                    ArrayList arrayList2 = Z.a;
                    int size = arrayList2.size();
                    int i = 0;
                    while (i < size) {
                        Object obj = arrayList2.get(i);
                        i++;
                        enf enfVar = (enf) obj;
                        float[] fArr = enfVar.a;
                        if (fArr != null) {
                            FloatBuffer allocate = FloatBuffer.allocate(fArr.length);
                            allocate.put(fArr);
                            allocate.rewind();
                        }
                        arrayList.add(new rgb(enfVar.b, enfVar.c, enfVar.d, enfVar.e, enfVar.f));
                    }
                }
                g(adf.NO_ERROR, elapsedRealtime, this.h, ir5Var, Z);
                this.h = false;
                float[] fArr2 = Z.b;
                if (fArr2 != null) {
                    FloatBuffer allocate2 = FloatBuffer.allocate(fArr2.length);
                    allocate2.put(fArr2);
                    allocate2.rewind();
                }
                sgbVar = new sgb(arrayList);
            } catch (RemoteException e) {
                g(adf.OPTIONAL_MODULE_INFERENCE_ERROR, elapsedRealtime, this.h, ir5Var, null);
                throw new sh7("Failed to run thin subject segmenter.", e);
            }
        }
        return sgbVar;
    }

    public final void f(adf adfVar, long j) {
        this.f.b(new m20(j, this, adfVar), ddf.ON_DEVICE_SUBJECT_SEGMENTATION_LOAD);
    }

    public final void g(adf adfVar, long j, boolean z, ir5 ir5Var, gnf gnfVar) {
        long elapsedRealtime = SystemClock.elapsedRealtime() - j;
        this.f.b(new slc(this, elapsedRealtime, adfVar, z, ir5Var, gnfVar), ddf.ON_DEVICE_SUBJECT_SEGMENTATION_INFERENCE);
        ewd ewdVar = new ewd((byte) 3);
        ewdVar.d = this.e.a();
        ewdVar.b = adfVar;
        ewdVar.c = Boolean.valueOf(z);
        vzd vzdVar = new vzd(ewdVar);
        ddf ddfVar = ddf.UNKNOWN_EVENT;
        mqb.c(1, new hbf(this.f, vzdVar, elapsedRealtime));
        long currentTimeMillis = System.currentTimeMillis();
        long j2 = currentTimeMillis - elapsedRealtime;
        qkc qkcVar = this.g;
        short s = adfVar.a;
        synchronized (qkcVar) {
            long elapsedRealtime2 = SystemClock.elapsedRealtime();
            if (((AtomicLong) qkcVar.c).get() != -1 && elapsedRealtime2 - ((AtomicLong) qkcVar.c).get() <= 1800000) {
                return;
            }
            ((mb4) qkcVar.b).i(new xmb(0, Arrays.asList(new jh7(24336, s, 0, j2, currentTimeMillis, null, null, 0, -1)))).addOnFailureListener(new hh2(qkcVar, elapsedRealtime2, (byte) 12));
        }
    }
}
