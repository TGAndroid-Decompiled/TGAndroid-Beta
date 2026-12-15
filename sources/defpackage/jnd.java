package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
public final class jnd extends wed {
    public final aod Z(ze1 ze1Var, kr5 kr5Var, mld mldVar) {
        aod wedVar;
        Parcel R = R();
        cwd.c(R, ze1Var);
        cwd.d(R, kr5Var);
        cwd.d(R, mldVar);
        Parcel T = T(R, 3);
        IBinder readStrongBinder = T.readStrongBinder();
        int i = und.b;
        if (readStrongBinder == null) {
            wedVar = 0;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.ICastSession");
            if (queryLocalInterface instanceof aod) {
                wedVar = (aod) queryLocalInterface;
            } else {
                wedVar = new wed(readStrongBinder, "com.google.android.gms.cast.framework.ICastSession", (byte) 3);
            }
        }
        T.recycle();
        return wedVar;
    }

    public final jpd a0(iz7 iz7Var, kr5 kr5Var, kr5 kr5Var2) {
        jpd wedVar;
        Parcel R = R();
        cwd.d(R, iz7Var);
        cwd.d(R, kr5Var);
        cwd.d(R, kr5Var2);
        Parcel T = T(R, 5);
        IBinder readStrongBinder = T.readStrongBinder();
        int i = apd.b;
        if (readStrongBinder == null) {
            wedVar = 0;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.IReconnectionService");
            if (queryLocalInterface instanceof jpd) {
                wedVar = (jpd) queryLocalInterface;
            } else {
                wedVar = new wed(readStrongBinder, "com.google.android.gms.cast.framework.IReconnectionService", (byte) 3);
            }
        }
        T.recycle();
        return wedVar;
    }

    public final cqd b0(String str, String str2, mld mldVar) {
        cqd wedVar;
        Parcel R = R();
        R.writeString(str);
        R.writeString(str2);
        cwd.d(R, mldVar);
        Parcel T = T(R, 2);
        IBinder readStrongBinder = T.readStrongBinder();
        int i = ypd.b;
        if (readStrongBinder == null) {
            wedVar = 0;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.ISession");
            if (queryLocalInterface instanceof cqd) {
                wedVar = (cqd) queryLocalInterface;
            } else {
                wedVar = new wed(readStrongBinder, "com.google.android.gms.cast.framework.ISession", (byte) 3);
            }
        }
        T.recycle();
        return wedVar;
    }

    public final pxe c0(iz7 iz7Var, mld mldVar, int i, int i2) {
        pxe wedVar;
        Parcel R = R();
        cwd.d(R, iz7Var);
        cwd.d(R, mldVar);
        R.writeInt(i);
        R.writeInt(i2);
        R.writeInt(0);
        R.writeLong(2097152L);
        R.writeInt(5);
        R.writeInt(333);
        R.writeInt(10000);
        Parcel T = T(R, 6);
        IBinder readStrongBinder = T.readStrongBinder();
        int i3 = bse.b;
        if (readStrongBinder == null) {
            wedVar = 0;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.media.internal.IFetchBitmapTask");
            if (queryLocalInterface instanceof pxe) {
                wedVar = (pxe) queryLocalInterface;
            } else {
                wedVar = new wed(readStrongBinder, "com.google.android.gms.cast.framework.media.internal.IFetchBitmapTask", (byte) 3);
            }
        }
        T.recycle();
        return wedVar;
    }

    public final pxe d0(iz7 iz7Var, iz7 iz7Var2, mld mldVar, int i, int i2) {
        pxe wedVar;
        Parcel R = R();
        cwd.d(R, iz7Var);
        cwd.d(R, iz7Var2);
        cwd.d(R, mldVar);
        R.writeInt(i);
        R.writeInt(i2);
        R.writeInt(0);
        R.writeLong(2097152L);
        R.writeInt(5);
        R.writeInt(333);
        R.writeInt(10000);
        Parcel T = T(R, 7);
        IBinder readStrongBinder = T.readStrongBinder();
        int i3 = bse.b;
        if (readStrongBinder == null) {
            wedVar = 0;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.media.internal.IFetchBitmapTask");
            if (queryLocalInterface instanceof pxe) {
                wedVar = (pxe) queryLocalInterface;
            } else {
                wedVar = new wed(readStrongBinder, "com.google.android.gms.cast.framework.media.internal.IFetchBitmapTask", (byte) 3);
            }
        }
        T.recycle();
        return wedVar;
    }
}
