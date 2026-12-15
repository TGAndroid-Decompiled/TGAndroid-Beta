package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
public final class hnd extends ued {
    public final ynd Z(ze1 ze1Var, jr5 jr5Var, kld kldVar) {
        ynd uedVar;
        Parcel R = R();
        awd.c(R, ze1Var);
        awd.d(R, jr5Var);
        awd.d(R, kldVar);
        Parcel T = T(R, 3);
        IBinder readStrongBinder = T.readStrongBinder();
        int i = snd.b;
        if (readStrongBinder == null) {
            uedVar = 0;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.ICastSession");
            if (queryLocalInterface instanceof ynd) {
                uedVar = (ynd) queryLocalInterface;
            } else {
                uedVar = new ued(readStrongBinder, "com.google.android.gms.cast.framework.ICastSession", (byte) 3);
            }
        }
        T.recycle();
        return uedVar;
    }

    public final hpd a0(hz7 hz7Var, jr5 jr5Var, jr5 jr5Var2) {
        hpd uedVar;
        Parcel R = R();
        awd.d(R, hz7Var);
        awd.d(R, jr5Var);
        awd.d(R, jr5Var2);
        Parcel T = T(R, 5);
        IBinder readStrongBinder = T.readStrongBinder();
        int i = yod.b;
        if (readStrongBinder == null) {
            uedVar = 0;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.IReconnectionService");
            if (queryLocalInterface instanceof hpd) {
                uedVar = (hpd) queryLocalInterface;
            } else {
                uedVar = new ued(readStrongBinder, "com.google.android.gms.cast.framework.IReconnectionService", (byte) 3);
            }
        }
        T.recycle();
        return uedVar;
    }

    public final aqd b0(String str, String str2, kld kldVar) {
        aqd uedVar;
        Parcel R = R();
        R.writeString(str);
        R.writeString(str2);
        awd.d(R, kldVar);
        Parcel T = T(R, 2);
        IBinder readStrongBinder = T.readStrongBinder();
        int i = wpd.b;
        if (readStrongBinder == null) {
            uedVar = 0;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.ISession");
            if (queryLocalInterface instanceof aqd) {
                uedVar = (aqd) queryLocalInterface;
            } else {
                uedVar = new ued(readStrongBinder, "com.google.android.gms.cast.framework.ISession", (byte) 3);
            }
        }
        T.recycle();
        return uedVar;
    }

    public final nxe c0(hz7 hz7Var, kld kldVar, int i, int i2) {
        nxe uedVar;
        Parcel R = R();
        awd.d(R, hz7Var);
        awd.d(R, kldVar);
        R.writeInt(i);
        R.writeInt(i2);
        R.writeInt(0);
        R.writeLong(2097152L);
        R.writeInt(5);
        R.writeInt(333);
        R.writeInt(10000);
        Parcel T = T(R, 6);
        IBinder readStrongBinder = T.readStrongBinder();
        int i3 = zre.b;
        if (readStrongBinder == null) {
            uedVar = 0;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.media.internal.IFetchBitmapTask");
            if (queryLocalInterface instanceof nxe) {
                uedVar = (nxe) queryLocalInterface;
            } else {
                uedVar = new ued(readStrongBinder, "com.google.android.gms.cast.framework.media.internal.IFetchBitmapTask", (byte) 3);
            }
        }
        T.recycle();
        return uedVar;
    }

    public final nxe d0(hz7 hz7Var, hz7 hz7Var2, kld kldVar, int i, int i2) {
        nxe uedVar;
        Parcel R = R();
        awd.d(R, hz7Var);
        awd.d(R, hz7Var2);
        awd.d(R, kldVar);
        R.writeInt(i);
        R.writeInt(i2);
        R.writeInt(0);
        R.writeLong(2097152L);
        R.writeInt(5);
        R.writeInt(333);
        R.writeInt(10000);
        Parcel T = T(R, 7);
        IBinder readStrongBinder = T.readStrongBinder();
        int i3 = zre.b;
        if (readStrongBinder == null) {
            uedVar = 0;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.media.internal.IFetchBitmapTask");
            if (queryLocalInterface instanceof nxe) {
                uedVar = (nxe) queryLocalInterface;
            } else {
                uedVar = new ued(readStrongBinder, "com.google.android.gms.cast.framework.media.internal.IFetchBitmapTask", (byte) 3);
            }
        }
        T.recycle();
        return uedVar;
    }
}
