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
public final class qsh extends jq6 {
    public static final tc4[] w = {l48.c};
    public static final ll2 x = ll2.c;
    public final Context d;
    public final rob e;
    public final mki f;
    public final dfi h;
    public boolean n;
    public boolean r;
    public fli s;

    public qsh(do7 do7Var, rob robVar, mki mkiVar, dfi dfiVar) {
        super((byte) 1);
        this.n = true;
        ryh.i(do7Var, "MlKitContext can not be null");
        ryh.i(robVar, "SubjectSegmenterOptions can not be null");
        this.d = do7Var.b();
        this.e = robVar;
        this.f = mkiVar;
        this.h = dfiVar;
    }

    @Override
    public final synchronized void h() {
        IInterface i5gVar;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        boolean z = false;
        try {
            z = ((oo7) Tasks.await(new u75(this.d, if4.p, jp.g, t75.c).f(new yai(w, (byte) 1)).addOnFailureListener(new Object()))).a;
        } catch (InterruptedException | ExecutionException e) {
            Log.e("OptionalModuleUtils", "Failed to complete the task of features availability check", e);
        }
        if (!z) {
            if (!this.r) {
                l48.b(this.d, w);
                this.r = true;
            }
            v(hbi.OPTIONAL_MODULE_NOT_AVAILABLE, elapsedRealtime);
            throw new eo7("Waiting for the subject segmentation optional module to be downloaded. Please wait.", 14);
        }
        try {
            fli fliVar = this.s;
            if (fliVar == null) {
                IBinder b = lw3.c(this.d, lw3.b, "com.google.android.gms.mlkit_subject_segmentation").b("com.google.android.gms.mlkit.segmentation.subject.SubjectSegmenterCreator");
                int i = ili.a;
                if (b == null) {
                    i5gVar = null;
                } else {
                    IInterface queryLocalInterface = b.queryLocalInterface("com.google.mlkit.vision.segmentation.subject.aidls.ISubjectSegmenterCreator");
                    if (queryLocalInterface instanceof jli) {
                        i5gVar = (jli) queryLocalInterface;
                    } else {
                        i5gVar = new i5g(b, "com.google.mlkit.vision.segmentation.subject.aidls.ISubjectSegmenterCreator", (byte) 8);
                    }
                }
                u08 u08Var = new u08(this.d);
                this.e.getClass();
                rob robVar = this.e;
                fliVar = ((hli) i5gVar).Z(u08Var, new pli(false, robVar.a, robVar.b, false, robVar.c));
                this.s = fliVar;
            }
            try {
                fliVar.getClass();
                Parcel obtain = Parcel.obtain();
                obtain.writeInterfaceToken(fliVar.c);
                fliVar.V(obtain, 1);
                v(hbi.NO_ERROR, elapsedRealtime);
            } catch (RemoteException e2) {
                v(hbi.OPTIONAL_MODULE_INIT_ERROR, elapsedRealtime);
                throw new eo7("Failed to init module subject segmenter", e2);
            }
        } catch (Exception e3) {
            v(hbi.OPTIONAL_MODULE_CREATE_ERROR, elapsedRealtime);
            throw new eo7("Failed to load subject segmentation module", e3);
        }
    }

    @Override
    public final synchronized void l() {
        try {
            fli fliVar = this.s;
            if (fliVar != null) {
                Parcel obtain = Parcel.obtain();
                obtain.writeInterfaceToken(fliVar.c);
                fliVar.V(obtain, 2);
            }
            this.s = null;
        } catch (RemoteException unused) {
            Log.e("SubjectSegmenterTask", "Failed to release subject segmenter");
            this.s = null;
        }
        this.n = true;
        mki mkiVar = this.f;
        kbi kbiVar = kbi.ON_DEVICE_SUBJECT_SEGMENTATION_CLOSE;
        mkiVar.getClass();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (mkiVar.d(kbiVar, elapsedRealtime)) {
            mkiVar.i.put(kbiVar, Long.valueOf(elapsedRealtime));
            sve sveVar = new sve((byte) 4);
            sveVar.d = qai.TYPE_THIN;
            zkg.a(1, new ue1(mkiVar, new cz(sveVar, 0), kbiVar, mkiVar.c(), (byte) 5));
        }
    }

    @Override
    public final Object u(bx5 bx5Var) {
        pob pobVar;
        synchronized (this) {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            fli fliVar = this.s;
            ryh.h(fliVar);
            zki zkiVar = new zki(-1, bx5Var.b, bx5Var.c, SystemClock.elapsedRealtime(), ifh.a(bx5Var.d));
            Bitmap bitmap = bx5Var.a;
            ryh.h(bitmap);
            try {
                nli Z = fliVar.Z(new u08(bitmap), zkiVar);
                ArrayList arrayList = new ArrayList();
                if (this.e.b) {
                    ArrayList arrayList2 = Z.a;
                    int size = arrayList2.size();
                    int i = 0;
                    while (i < size) {
                        Object obj = arrayList2.get(i);
                        i++;
                        lli lliVar = (lli) obj;
                        float[] fArr = lliVar.a;
                        if (fArr != null) {
                            FloatBuffer allocate = FloatBuffer.allocate(fArr.length);
                            allocate.put(fArr);
                            allocate.rewind();
                        }
                        arrayList.add(new oob(lliVar.b, lliVar.c, lliVar.d, lliVar.e, lliVar.f));
                    }
                }
                w(hbi.NO_ERROR, elapsedRealtime, this.n, bx5Var, Z);
                this.n = false;
                float[] fArr2 = Z.b;
                if (fArr2 != null) {
                    FloatBuffer allocate2 = FloatBuffer.allocate(fArr2.length);
                    allocate2.put(fArr2);
                    allocate2.rewind();
                }
                pobVar = new pob(arrayList);
            } catch (RemoteException e) {
                w(hbi.OPTIONAL_MODULE_INFERENCE_ERROR, elapsedRealtime, this.n, bx5Var, null);
                throw new eo7("Failed to run thin subject segmenter.", e);
            }
        }
        return pobVar;
    }

    public final void v(hbi hbiVar, long j) {
        this.f.b(new n40(j, this, hbiVar), kbi.ON_DEVICE_SUBJECT_SEGMENTATION_LOAD);
    }

    public final void w(hbi hbiVar, long j, boolean z, bx5 bx5Var, nli nliVar) {
        long elapsedRealtime = SystemClock.elapsedRealtime() - j;
        this.f.b(new wjf(this, elapsedRealtime, hbiVar, z, bx5Var, nliVar), kbi.ON_DEVICE_SUBJECT_SEGMENTATION_INFERENCE);
        sbg sbgVar = new sbg((byte) 15);
        sbgVar.d = this.e.a();
        sbgVar.b = hbiVar;
        sbgVar.c = Boolean.valueOf(z);
        hyg hygVar = new hyg(sbgVar);
        kbi kbiVar = kbi.UNKNOWN_EVENT;
        zkg.a(1, new p9i(this.f, hygVar, elapsedRealtime));
        long currentTimeMillis = System.currentTimeMillis();
        long j2 = currentTimeMillis - elapsedRealtime;
        dfi dfiVar = this.h;
        short s = hbiVar.a;
        synchronized (dfiVar) {
            long elapsedRealtime2 = SystemClock.elapsedRealtime();
            if (((AtomicLong) dfiVar.b).get() != -1 && elapsedRealtime2 - ((AtomicLong) dfiVar.b).get() <= 1800000) {
                return;
            }
            ((if4) dfiVar.a).i(new die(0, Arrays.asList(new vn7(24336, s, 0, j2, currentTimeMillis, null, null, 0, -1)))).addOnFailureListener(new ui2(dfiVar, elapsedRealtime2, (byte) 15));
        }
    }
}
