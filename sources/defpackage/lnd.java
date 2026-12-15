package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
public final class lnd extends yed {
    public final cod Z(ze1 ze1Var, mr5 mr5Var, old oldVar) {
        cod yedVar;
        Parcel R = R();
        ewd.c(R, ze1Var);
        ewd.d(R, mr5Var);
        ewd.d(R, oldVar);
        Parcel T = T(R, 3);
        IBinder readStrongBinder = T.readStrongBinder();
        int i = wnd.b;
        if (readStrongBinder == null) {
            yedVar = 0;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.ICastSession");
            if (queryLocalInterface instanceof cod) {
                yedVar = (cod) queryLocalInterface;
            } else {
                yedVar = new yed(readStrongBinder, "com.google.android.gms.cast.framework.ICastSession", (byte) 3);
            }
        }
        T.recycle();
        return yedVar;
    }

    public final lpd a0(kz7 kz7Var, mr5 mr5Var, mr5 mr5Var2) {
        lpd yedVar;
        Parcel R = R();
        ewd.d(R, kz7Var);
        ewd.d(R, mr5Var);
        ewd.d(R, mr5Var2);
        Parcel T = T(R, 5);
        IBinder readStrongBinder = T.readStrongBinder();
        int i = cpd.b;
        if (readStrongBinder == null) {
            yedVar = 0;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.IReconnectionService");
            if (queryLocalInterface instanceof lpd) {
                yedVar = (lpd) queryLocalInterface;
            } else {
                yedVar = new yed(readStrongBinder, "com.google.android.gms.cast.framework.IReconnectionService", (byte) 3);
            }
        }
        T.recycle();
        return yedVar;
    }

    public final eqd b0(String str, String str2, old oldVar) {
        eqd yedVar;
        Parcel R = R();
        R.writeString(str);
        R.writeString(str2);
        ewd.d(R, oldVar);
        Parcel T = T(R, 2);
        IBinder readStrongBinder = T.readStrongBinder();
        int i = aqd.b;
        if (readStrongBinder == null) {
            yedVar = 0;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.ISession");
            if (queryLocalInterface instanceof eqd) {
                yedVar = (eqd) queryLocalInterface;
            } else {
                yedVar = new yed(readStrongBinder, "com.google.android.gms.cast.framework.ISession", (byte) 3);
            }
        }
        T.recycle();
        return yedVar;
    }

    public final rxe c0(kz7 kz7Var, old oldVar, int i, int i2) {
        rxe yedVar;
        Parcel R = R();
        ewd.d(R, kz7Var);
        ewd.d(R, oldVar);
        R.writeInt(i);
        R.writeInt(i2);
        R.writeInt(0);
        R.writeLong(2097152L);
        R.writeInt(5);
        R.writeInt(333);
        R.writeInt(10000);
        Parcel T = T(R, 6);
        IBinder readStrongBinder = T.readStrongBinder();
        int i3 = dse.b;
        if (readStrongBinder == null) {
            yedVar = 0;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.media.internal.IFetchBitmapTask");
            if (queryLocalInterface instanceof rxe) {
                yedVar = (rxe) queryLocalInterface;
            } else {
                yedVar = new yed(readStrongBinder, "com.google.android.gms.cast.framework.media.internal.IFetchBitmapTask", (byte) 3);
            }
        }
        T.recycle();
        return yedVar;
    }

    public final rxe d0(kz7 kz7Var, kz7 kz7Var2, old oldVar, int i, int i2) {
        rxe yedVar;
        Parcel R = R();
        ewd.d(R, kz7Var);
        ewd.d(R, kz7Var2);
        ewd.d(R, oldVar);
        R.writeInt(i);
        R.writeInt(i2);
        R.writeInt(0);
        R.writeLong(2097152L);
        R.writeInt(5);
        R.writeInt(333);
        R.writeInt(10000);
        Parcel T = T(R, 7);
        IBinder readStrongBinder = T.readStrongBinder();
        int i3 = dse.b;
        if (readStrongBinder == null) {
            yedVar = 0;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.media.internal.IFetchBitmapTask");
            if (queryLocalInterface instanceof rxe) {
                yedVar = (rxe) queryLocalInterface;
            } else {
                yedVar = new yed(readStrongBinder, "com.google.android.gms.cast.framework.media.internal.IFetchBitmapTask", (byte) 3);
            }
        }
        T.recycle();
        return yedVar;
    }
}
