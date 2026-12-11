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
public final class bxc implements fpd {
    public boolean a;
    public boolean b;
    public final Object c;
    public final Object d;
    public Object e;

    public bxc(Context context, Looper looper, epb epbVar) {
        this.c = new sxa(context.getApplicationContext(), (byte) 6);
        this.d = epbVar.a(looper, null);
        this.e = epbVar.a(Looper.getMainLooper(), null);
    }

    public final void a(boolean z, boolean z2) {
        gpb gpbVar = (gpb) this.d;
        if (z && z2) {
            gpbVar.e(new x14(this, z, z2, (byte) 5));
            return;
        }
        AtomicBoolean atomicBoolean = new AtomicBoolean(true);
        ((gpb) this.e).a.postDelayed(new xvc(this, atomicBoolean, (byte) 5), 1000L);
        gpbVar.e(new mb1(this, atomicBoolean, z, z2, (byte) 6));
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
    public final ArrayList d(vv5 vv5Var) {
        if (((hjf) this.e) == null) {
            zzb();
        }
        hjf hjfVar = (hjf) this.e;
        f5f.h(hjfVar);
        if (!this.a) {
            try {
                hjfVar.V(hjfVar.R(), 1);
                this.a = true;
            } catch (RemoteException e) {
                throw new am7("Failed to init thin image labeler.", e);
            }
        }
        int i = vv5Var.b;
        int i2 = vv5Var.c;
        int a = w5e.a(vv5Var.d);
        long elapsedRealtime = SystemClock.elapsedRealtime();
        Bitmap bitmap = vv5Var.a;
        f5f.h(bitmap);
        hy7 hy7Var = new hy7(bitmap);
        try {
            Parcel R = hjfVar.R();
            int i3 = lud.a;
            R.writeStrongBinder(hy7Var);
            R.writeInt(1);
            int r = i7f.r(R, 20293);
            i7f.q(R, 1, 4);
            R.writeInt(-1);
            i7f.q(R, 2, 4);
            R.writeInt(i);
            i7f.q(R, 3, 4);
            R.writeInt(i2);
            i7f.q(R, 4, 4);
            R.writeInt(a);
            i7f.q(R, 5, 8);
            R.writeLong(elapsedRealtime);
            i7f.s(R, r);
            Parcel T = hjfVar.T(R, 3);
            ArrayList createTypedArrayList = T.createTypedArrayList(rjf.CREATOR);
            T.recycle();
            ArrayList arrayList = new ArrayList();
            int size = createTypedArrayList.size();
            int i4 = 0;
            while (i4 < size) {
                Object obj = createTypedArrayList.get(i4);
                i4++;
                rjf rjfVar = (rjf) obj;
                arrayList.add(new ur5(rjfVar.b, rjfVar.d, rjfVar.a, rjfVar.c));
            }
            return arrayList;
        } catch (RemoteException e2) {
            throw new am7("Failed to run thin image labeler.", e2);
        }
    }

    @Override
    public final void zzb() {
        IInterface tcdVar;
        Context context = (Context) this.c;
        if (((hjf) this.e) != null) {
            return;
        }
        try {
            IBinder b = fv3.c(context, fv3.b, "com.google.android.gms.vision.ica").b("com.google.android.gms.vision.label.mlkit.ImageLabelerCreator");
            int i = mjf.b;
            if (b == null) {
                tcdVar = null;
            } else {
                IInterface queryLocalInterface = b.queryLocalInterface("com.google.mlkit.vision.label.aidls.IImageLabelerCreator");
                if (queryLocalInterface instanceof ojf) {
                    tcdVar = (ojf) queryLocalInterface;
                } else {
                    tcdVar = new tcd(b, "com.google.mlkit.vision.label.aidls.IImageLabelerCreator", (byte) 7);
                }
            }
            this.e = ((jjf) tcdVar).Z(new hy7(context), new wjf(((xr5) this.d).a, -1));
        } catch (RemoteException e) {
            throw new am7("Failed to create thin image labeler.", e);
        } catch (cv3 unused) {
            if (!this.b) {
                g18.a(context);
                this.b = true;
            }
            throw new am7("Waiting for the label optional module to be downloaded. Please wait.", 14);
        }
    }

    @Override
    public final void zzc() {
        hjf hjfVar = (hjf) this.e;
        if (hjfVar != null) {
            try {
                hjfVar.V(hjfVar.R(), 2);
            } catch (RemoteException unused) {
                Log.e("DecoupledImageLabeler", "Failed to release thin image labeler.");
            }
            this.e = null;
            this.a = false;
        }
    }

    public bxc(Context context, xr5 xr5Var) {
        this.c = context;
        this.d = xr5Var;
    }
}
