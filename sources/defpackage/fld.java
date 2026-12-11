package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
public final class fld extends tcd {
    public final wld Z(ve1 ve1Var, mq5 mq5Var, hjd hjdVar) {
        wld tcdVar;
        Parcel R = R();
        ztd.c(R, ve1Var);
        ztd.d(R, mq5Var);
        ztd.d(R, hjdVar);
        Parcel T = T(R, 3);
        IBinder readStrongBinder = T.readStrongBinder();
        int i = qld.b;
        if (readStrongBinder == null) {
            tcdVar = 0;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.ICastSession");
            if (queryLocalInterface instanceof wld) {
                tcdVar = (wld) queryLocalInterface;
            } else {
                tcdVar = new tcd(readStrongBinder, "com.google.android.gms.cast.framework.ICastSession", (byte) 3);
            }
        }
        T.recycle();
        return tcdVar;
    }

    public final fnd a0(hy7 hy7Var, mq5 mq5Var, mq5 mq5Var2) {
        fnd tcdVar;
        Parcel R = R();
        ztd.d(R, hy7Var);
        ztd.d(R, mq5Var);
        ztd.d(R, mq5Var2);
        Parcel T = T(R, 5);
        IBinder readStrongBinder = T.readStrongBinder();
        int i = wmd.b;
        if (readStrongBinder == null) {
            tcdVar = 0;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.IReconnectionService");
            if (queryLocalInterface instanceof fnd) {
                tcdVar = (fnd) queryLocalInterface;
            } else {
                tcdVar = new tcd(readStrongBinder, "com.google.android.gms.cast.framework.IReconnectionService", (byte) 3);
            }
        }
        T.recycle();
        return tcdVar;
    }

    public final ynd b0(String str, String str2, hjd hjdVar) {
        ynd tcdVar;
        Parcel R = R();
        R.writeString(str);
        R.writeString(str2);
        ztd.d(R, hjdVar);
        Parcel T = T(R, 2);
        IBinder readStrongBinder = T.readStrongBinder();
        int i = und.b;
        if (readStrongBinder == null) {
            tcdVar = 0;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.ISession");
            if (queryLocalInterface instanceof ynd) {
                tcdVar = (ynd) queryLocalInterface;
            } else {
                tcdVar = new tcd(readStrongBinder, "com.google.android.gms.cast.framework.ISession", (byte) 3);
            }
        }
        T.recycle();
        return tcdVar;
    }

    public final kve c0(hy7 hy7Var, hjd hjdVar, int i, int i2) {
        kve tcdVar;
        Parcel R = R();
        ztd.d(R, hy7Var);
        ztd.d(R, hjdVar);
        R.writeInt(i);
        R.writeInt(i2);
        R.writeInt(0);
        R.writeLong(2097152L);
        R.writeInt(5);
        R.writeInt(333);
        R.writeInt(10000);
        Parcel T = T(R, 6);
        IBinder readStrongBinder = T.readStrongBinder();
        int i3 = wpe.b;
        if (readStrongBinder == null) {
            tcdVar = 0;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.media.internal.IFetchBitmapTask");
            if (queryLocalInterface instanceof kve) {
                tcdVar = (kve) queryLocalInterface;
            } else {
                tcdVar = new tcd(readStrongBinder, "com.google.android.gms.cast.framework.media.internal.IFetchBitmapTask", (byte) 3);
            }
        }
        T.recycle();
        return tcdVar;
    }

    public final kve d0(hy7 hy7Var, hy7 hy7Var2, hjd hjdVar, int i, int i2) {
        kve tcdVar;
        Parcel R = R();
        ztd.d(R, hy7Var);
        ztd.d(R, hy7Var2);
        ztd.d(R, hjdVar);
        R.writeInt(i);
        R.writeInt(i2);
        R.writeInt(0);
        R.writeLong(2097152L);
        R.writeInt(5);
        R.writeInt(333);
        R.writeInt(10000);
        Parcel T = T(R, 7);
        IBinder readStrongBinder = T.readStrongBinder();
        int i3 = wpe.b;
        if (readStrongBinder == null) {
            tcdVar = 0;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.media.internal.IFetchBitmapTask");
            if (queryLocalInterface instanceof kve) {
                tcdVar = (kve) queryLocalInterface;
            } else {
                tcdVar = new tcd(readStrongBinder, "com.google.android.gms.cast.framework.media.internal.IFetchBitmapTask", (byte) 3);
            }
        }
        T.recycle();
        return tcdVar;
    }
}
