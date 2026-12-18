package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.Parcel;
import android.os.RemoteException;
import android.os.SystemClock;
import android.util.Log;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
public final class q9d implements s1e {
    public boolean a;
    public boolean b;
    public final Object c;
    public final Object d;
    public Object e;

    public q9d(Context context, Looper looper, dzb dzbVar) {
        this.c = new hsa(context.getApplicationContext(), (byte) 8);
        this.d = dzbVar.a(looper, null);
        this.e = dzbVar.a(Looper.getMainLooper(), null);
    }

    public final void a(boolean z, boolean z2) {
        fzb fzbVar = (fzb) this.d;
        if (z && z2) {
            fzbVar.f(new i54(this, z, z2, (byte) 5));
            return;
        }
        AtomicBoolean atomicBoolean = new AtomicBoolean(true);
        ((fzb) this.e).g(new gyc(this, atomicBoolean, (byte) 27), 1000L);
        fzbVar.f(new gc1(this, atomicBoolean, z, z2, (byte) 6));
    }

    public final void b(boolean z) {
        if (this.b != z) {
            this.b = z;
            if (this.a) {
                a(true, z);
            }
        }
    }

    @Override
    public final ArrayList d(q16 q16Var) {
        if (((uvf) this.e) == null) {
            zzb();
        }
        uvf uvfVar = (uvf) this.e;
        mif.h(uvfVar);
        if (!this.a) {
            try {
                uvfVar.V(uvfVar.R(), 1);
                this.a = true;
            } catch (RemoteException e) {
                throw new us7("Failed to init thin image labeler.", e);
            }
        }
        int i = q16Var.b;
        int i2 = q16Var.c;
        int a = kke.a(q16Var.d);
        long elapsedRealtime = SystemClock.elapsedRealtime();
        Bitmap bitmap = q16Var.a;
        mif.h(bitmap);
        l58 l58Var = new l58(bitmap);
        try {
            Parcel R = uvfVar.R();
            int i3 = x6e.a;
            R.writeStrongBinder(l58Var);
            R.writeInt(1);
            int r = hkf.r(R, 20293);
            hkf.q(R, 1, 4);
            R.writeInt(-1);
            hkf.q(R, 2, 4);
            R.writeInt(i);
            hkf.q(R, 3, 4);
            R.writeInt(i2);
            hkf.q(R, 4, 4);
            R.writeInt(a);
            hkf.q(R, 5, 8);
            R.writeLong(elapsedRealtime);
            hkf.s(R, r);
            Parcel T = uvfVar.T(R, 3);
            ArrayList createTypedArrayList = T.createTypedArrayList(dwf.CREATOR);
            T.recycle();
            ArrayList arrayList = new ArrayList();
            int size = createTypedArrayList.size();
            int i4 = 0;
            while (i4 < size) {
                Object obj = createTypedArrayList.get(i4);
                i4++;
                dwf dwfVar = (dwf) obj;
                arrayList.add(new px5(dwfVar.b, dwfVar.d, dwfVar.a, dwfVar.c));
            }
            return arrayList;
        } catch (RemoteException e2) {
            throw new us7("Failed to run thin image labeler.", e2);
        }
    }

    @Override
    public final void zzb() {
        IInterface kpdVar;
        Context context = (Context) this.c;
        if (((uvf) this.e) != null) {
            return;
        }
        try {
            IBinder b = jy3.c(context, jy3.b, "com.google.android.gms.vision.ica").b("com.google.android.gms.vision.label.mlkit.ImageLabelerCreator");
            int i = yvf.b;
            if (b == null) {
                kpdVar = null;
            } else {
                IInterface queryLocalInterface = b.queryLocalInterface("com.google.mlkit.vision.label.aidls.IImageLabelerCreator");
                if (queryLocalInterface instanceof awf) {
                    kpdVar = (awf) queryLocalInterface;
                } else {
                    kpdVar = new kpd(b, "com.google.mlkit.vision.label.aidls.IImageLabelerCreator", (byte) 7);
                }
            }
            this.e = ((wvf) kpdVar).Z(new l58(context), new iwf(((sx5) this.d).a, -1));
        } catch (RemoteException e) {
            throw new us7("Failed to create thin image labeler.", e);
        } catch (gy3 unused) {
            if (!this.b) {
                a98.a(context);
                this.b = true;
            }
            throw new us7("Waiting for the label optional module to be downloaded. Please wait.", 14);
        }
    }

    @Override
    public final void zzc() {
        uvf uvfVar = (uvf) this.e;
        if (uvfVar != null) {
            try {
                uvfVar.V(uvfVar.R(), 2);
            } catch (RemoteException unused) {
                Log.e("DecoupledImageLabeler", "Failed to release thin image labeler.");
            }
            this.e = null;
            this.a = false;
        }
    }

    public q9d(Context context, sx5 sx5Var) {
        this.c = context;
        this.d = sx5Var;
    }
}
