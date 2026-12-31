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
public final class txf implements epg {
    public boolean a;
    public boolean b;
    public final Object c;
    public final Object d;
    public Object e;

    public txf(Context context, Looper looper, xjb xjbVar) {
        this.c = new k49(context.getApplicationContext(), (byte) 19);
        this.d = xjbVar.a(looper, null);
        this.e = xjbVar.a(Looper.getMainLooper(), null);
    }

    public final void a(boolean z, boolean z2) {
        zjb zjbVar = (zjb) this.d;
        if (z && z2) {
            zjbVar.f(new m14(this, z, z2, (byte) 5));
            return;
        }
        AtomicBoolean atomicBoolean = new AtomicBoolean(true);
        ((zjb) this.e).g(new psf(this, atomicBoolean, (byte) 11), 1000L);
        zjbVar.f(new db1(this, atomicBoolean, z, z2, (byte) 6));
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
    public final ArrayList e(rt5 rt5Var) {
        if (((bji) this.e) == null) {
            zzb();
        }
        bji bjiVar = (bji) this.e;
        z6i.h(bjiVar);
        if (!this.a) {
            try {
                bjiVar.V(bjiVar.R(), 1);
                this.a = true;
            } catch (RemoteException e) {
                throw new yj7("Failed to init thin image labeler.", e);
            }
        }
        int i = rt5Var.b;
        int i2 = rt5Var.c;
        int a = aoh.a(rt5Var.d);
        long elapsedRealtime = SystemClock.elapsedRealtime();
        Bitmap bitmap = rt5Var.a;
        z6i.h(bitmap);
        nw7 nw7Var = new nw7(bitmap);
        try {
            Parcel R = bjiVar.R();
            int i3 = kug.a;
            R.writeStrongBinder(nw7Var);
            R.writeInt(1);
            int r = o8i.r(R, 20293);
            o8i.q(R, 1, 4);
            R.writeInt(-1);
            o8i.q(R, 2, 4);
            R.writeInt(i);
            o8i.q(R, 3, 4);
            R.writeInt(i2);
            o8i.q(R, 4, 4);
            R.writeInt(a);
            o8i.q(R, 5, 8);
            R.writeLong(elapsedRealtime);
            o8i.s(R, r);
            Parcel T = bjiVar.T(R, 3);
            ArrayList createTypedArrayList = T.createTypedArrayList(lji.CREATOR);
            T.recycle();
            ArrayList arrayList = new ArrayList();
            int size = createTypedArrayList.size();
            int i4 = 0;
            while (i4 < size) {
                Object obj = createTypedArrayList.get(i4);
                i4++;
                lji ljiVar = (lji) obj;
                arrayList.add(new tp5(ljiVar.b, ljiVar.d, ljiVar.a, ljiVar.c));
            }
            return arrayList;
        } catch (RemoteException e2) {
            throw new yj7("Failed to run thin image labeler.", e2);
        }
    }

    @Override
    public final void zzb() {
        IInterface ycgVar;
        Context context = (Context) this.c;
        if (((bji) this.e) != null) {
            return;
        }
        try {
            IBinder b = vu3.c(context, vu3.b, "com.google.android.gms.vision.ica").b("com.google.android.gms.vision.label.mlkit.ImageLabelerCreator");
            int i = gji.b;
            if (b == null) {
                ycgVar = null;
            } else {
                IInterface queryLocalInterface = b.queryLocalInterface("com.google.mlkit.vision.label.aidls.IImageLabelerCreator");
                if (queryLocalInterface instanceof iji) {
                    ycgVar = (iji) queryLocalInterface;
                } else {
                    ycgVar = new ycg(b, "com.google.mlkit.vision.label.aidls.IImageLabelerCreator", (byte) 7);
                }
            }
            this.e = ((dji) ycgVar).Z(new nw7(context), new qji(((wp5) this.d).a, -1));
        } catch (RemoteException e) {
            throw new yj7("Failed to create thin image labeler.", e);
        } catch (su3 unused) {
            if (!this.b) {
                b08.a(context);
                this.b = true;
            }
            throw new yj7("Waiting for the label optional module to be downloaded. Please wait.", 14);
        }
    }

    @Override
    public final void zzc() {
        bji bjiVar = (bji) this.e;
        if (bjiVar != null) {
            try {
                bjiVar.V(bjiVar.R(), 2);
            } catch (RemoteException unused) {
                Log.e("DecoupledImageLabeler", "Failed to release thin image labeler.");
            }
            this.e = null;
            this.a = false;
        }
    }

    public txf(Context context, wp5 wp5Var) {
        this.c = context;
        this.d = wp5Var;
    }
}
