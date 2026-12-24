package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
public final class tqd extends iid {
    public final krd Z(ve1 ve1Var, xr5 xr5Var, wod wodVar) {
        krd iidVar;
        Parcel R = R();
        ozd.c(R, ve1Var);
        ozd.d(R, xr5Var);
        ozd.d(R, wodVar);
        Parcel T = T(R, 3);
        IBinder readStrongBinder = T.readStrongBinder();
        int i = erd.b;
        if (readStrongBinder == null) {
            iidVar = 0;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.ICastSession");
            if (queryLocalInterface instanceof krd) {
                iidVar = (krd) queryLocalInterface;
            } else {
                iidVar = new iid(readStrongBinder, "com.google.android.gms.cast.framework.ICastSession", (byte) 3);
            }
        }
        T.recycle();
        return iidVar;
    }

    public final tsd a0(o08 o08Var, xr5 xr5Var, xr5 xr5Var2) {
        tsd iidVar;
        Parcel R = R();
        ozd.d(R, o08Var);
        ozd.d(R, xr5Var);
        ozd.d(R, xr5Var2);
        Parcel T = T(R, 5);
        IBinder readStrongBinder = T.readStrongBinder();
        int i = ksd.b;
        if (readStrongBinder == null) {
            iidVar = 0;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.IReconnectionService");
            if (queryLocalInterface instanceof tsd) {
                iidVar = (tsd) queryLocalInterface;
            } else {
                iidVar = new iid(readStrongBinder, "com.google.android.gms.cast.framework.IReconnectionService", (byte) 3);
            }
        }
        T.recycle();
        return iidVar;
    }

    public final mtd b0(String str, String str2, wod wodVar) {
        mtd iidVar;
        Parcel R = R();
        R.writeString(str);
        R.writeString(str2);
        ozd.d(R, wodVar);
        Parcel T = T(R, 2);
        IBinder readStrongBinder = T.readStrongBinder();
        int i = itd.b;
        if (readStrongBinder == null) {
            iidVar = 0;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.ISession");
            if (queryLocalInterface instanceof mtd) {
                iidVar = (mtd) queryLocalInterface;
            } else {
                iidVar = new iid(readStrongBinder, "com.google.android.gms.cast.framework.ISession", (byte) 3);
            }
        }
        T.recycle();
        return iidVar;
    }

    public final z0f c0(o08 o08Var, wod wodVar, int i, int i2) {
        z0f iidVar;
        Parcel R = R();
        ozd.d(R, o08Var);
        ozd.d(R, wodVar);
        R.writeInt(i);
        R.writeInt(i2);
        R.writeInt(0);
        R.writeLong(2097152L);
        R.writeInt(5);
        R.writeInt(333);
        R.writeInt(10000);
        Parcel T = T(R, 6);
        IBinder readStrongBinder = T.readStrongBinder();
        int i3 = lve.b;
        if (readStrongBinder == null) {
            iidVar = 0;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.media.internal.IFetchBitmapTask");
            if (queryLocalInterface instanceof z0f) {
                iidVar = (z0f) queryLocalInterface;
            } else {
                iidVar = new iid(readStrongBinder, "com.google.android.gms.cast.framework.media.internal.IFetchBitmapTask", (byte) 3);
            }
        }
        T.recycle();
        return iidVar;
    }

    public final z0f d0(o08 o08Var, o08 o08Var2, wod wodVar, int i, int i2) {
        z0f iidVar;
        Parcel R = R();
        ozd.d(R, o08Var);
        ozd.d(R, o08Var2);
        ozd.d(R, wodVar);
        R.writeInt(i);
        R.writeInt(i2);
        R.writeInt(0);
        R.writeLong(2097152L);
        R.writeInt(5);
        R.writeInt(333);
        R.writeInt(10000);
        Parcel T = T(R, 7);
        IBinder readStrongBinder = T.readStrongBinder();
        int i3 = lve.b;
        if (readStrongBinder == null) {
            iidVar = 0;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.media.internal.IFetchBitmapTask");
            if (queryLocalInterface instanceof z0f) {
                iidVar = (z0f) queryLocalInterface;
            } else {
                iidVar = new iid(readStrongBinder, "com.google.android.gms.cast.framework.media.internal.IFetchBitmapTask", (byte) 3);
            }
        }
        T.recycle();
        return iidVar;
    }
}
