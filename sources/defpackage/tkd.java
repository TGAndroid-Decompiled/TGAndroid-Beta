package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
public final class tkd extends hcd {
    public final kld Z(re1 re1Var, jp5 jp5Var, wid widVar) {
        kld hcdVar;
        Parcel R = R();
        ntd.c(R, re1Var);
        ntd.d(R, jp5Var);
        ntd.d(R, widVar);
        Parcel T = T(R, 3);
        IBinder readStrongBinder = T.readStrongBinder();
        int i = eld.b;
        if (readStrongBinder == null) {
            hcdVar = 0;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.ICastSession");
            if (queryLocalInterface instanceof kld) {
                hcdVar = (kld) queryLocalInterface;
            } else {
                hcdVar = new hcd(readStrongBinder, "com.google.android.gms.cast.framework.ICastSession", (byte) 3);
            }
        }
        T.recycle();
        return hcdVar;
    }

    public final tmd a0(px7 px7Var, jp5 jp5Var, jp5 jp5Var2) {
        tmd hcdVar;
        Parcel R = R();
        ntd.d(R, px7Var);
        ntd.d(R, jp5Var);
        ntd.d(R, jp5Var2);
        Parcel T = T(R, 5);
        IBinder readStrongBinder = T.readStrongBinder();
        int i = kmd.b;
        if (readStrongBinder == null) {
            hcdVar = 0;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.IReconnectionService");
            if (queryLocalInterface instanceof tmd) {
                hcdVar = (tmd) queryLocalInterface;
            } else {
                hcdVar = new hcd(readStrongBinder, "com.google.android.gms.cast.framework.IReconnectionService", (byte) 3);
            }
        }
        T.recycle();
        return hcdVar;
    }

    public final mnd b0(String str, String str2, wid widVar) {
        mnd hcdVar;
        Parcel R = R();
        R.writeString(str);
        R.writeString(str2);
        ntd.d(R, widVar);
        Parcel T = T(R, 2);
        IBinder readStrongBinder = T.readStrongBinder();
        int i = ind.b;
        if (readStrongBinder == null) {
            hcdVar = 0;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.ISession");
            if (queryLocalInterface instanceof mnd) {
                hcdVar = (mnd) queryLocalInterface;
            } else {
                hcdVar = new hcd(readStrongBinder, "com.google.android.gms.cast.framework.ISession", (byte) 3);
            }
        }
        T.recycle();
        return hcdVar;
    }

    public final zue c0(px7 px7Var, wid widVar, int i, int i2) {
        zue hcdVar;
        Parcel R = R();
        ntd.d(R, px7Var);
        ntd.d(R, widVar);
        R.writeInt(i);
        R.writeInt(i2);
        R.writeInt(0);
        R.writeLong(2097152L);
        R.writeInt(5);
        R.writeInt(333);
        R.writeInt(10000);
        Parcel T = T(R, 6);
        IBinder readStrongBinder = T.readStrongBinder();
        int i3 = lpe.b;
        if (readStrongBinder == null) {
            hcdVar = 0;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.media.internal.IFetchBitmapTask");
            if (queryLocalInterface instanceof zue) {
                hcdVar = (zue) queryLocalInterface;
            } else {
                hcdVar = new hcd(readStrongBinder, "com.google.android.gms.cast.framework.media.internal.IFetchBitmapTask", (byte) 3);
            }
        }
        T.recycle();
        return hcdVar;
    }

    public final zue d0(px7 px7Var, px7 px7Var2, wid widVar, int i, int i2) {
        zue hcdVar;
        Parcel R = R();
        ntd.d(R, px7Var);
        ntd.d(R, px7Var2);
        ntd.d(R, widVar);
        R.writeInt(i);
        R.writeInt(i2);
        R.writeInt(0);
        R.writeLong(2097152L);
        R.writeInt(5);
        R.writeInt(333);
        R.writeInt(10000);
        Parcel T = T(R, 7);
        IBinder readStrongBinder = T.readStrongBinder();
        int i3 = lpe.b;
        if (readStrongBinder == null) {
            hcdVar = 0;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.media.internal.IFetchBitmapTask");
            if (queryLocalInterface instanceof zue) {
                hcdVar = (zue) queryLocalInterface;
            } else {
                hcdVar = new hcd(readStrongBinder, "com.google.android.gms.cast.framework.media.internal.IFetchBitmapTask", (byte) 3);
            }
        }
        T.recycle();
        return hcdVar;
    }
}
