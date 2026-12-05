package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
public final class okd extends bcd {
    public final fld Z(me1 me1Var, dp5 dp5Var, qid qidVar) {
        fld bcdVar;
        Parcel R = R();
        itd.c(R, me1Var);
        itd.d(R, dp5Var);
        itd.d(R, qidVar);
        Parcel T = T(R, 3);
        IBinder readStrongBinder = T.readStrongBinder();
        int i = zkd.b;
        if (readStrongBinder == null) {
            bcdVar = 0;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.ICastSession");
            if (queryLocalInterface instanceof fld) {
                bcdVar = (fld) queryLocalInterface;
            } else {
                bcdVar = new bcd(readStrongBinder, "com.google.android.gms.cast.framework.ICastSession", (byte) 3);
            }
        }
        T.recycle();
        return bcdVar;
    }

    public final omd a0(ix7 ix7Var, dp5 dp5Var, dp5 dp5Var2) {
        omd bcdVar;
        Parcel R = R();
        itd.d(R, ix7Var);
        itd.d(R, dp5Var);
        itd.d(R, dp5Var2);
        Parcel T = T(R, 5);
        IBinder readStrongBinder = T.readStrongBinder();
        int i = fmd.b;
        if (readStrongBinder == null) {
            bcdVar = 0;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.IReconnectionService");
            if (queryLocalInterface instanceof omd) {
                bcdVar = (omd) queryLocalInterface;
            } else {
                bcdVar = new bcd(readStrongBinder, "com.google.android.gms.cast.framework.IReconnectionService", (byte) 3);
            }
        }
        T.recycle();
        return bcdVar;
    }

    public final hnd b0(String str, String str2, qid qidVar) {
        hnd bcdVar;
        Parcel R = R();
        R.writeString(str);
        R.writeString(str2);
        itd.d(R, qidVar);
        Parcel T = T(R, 2);
        IBinder readStrongBinder = T.readStrongBinder();
        int i = dnd.b;
        if (readStrongBinder == null) {
            bcdVar = 0;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.ISession");
            if (queryLocalInterface instanceof hnd) {
                bcdVar = (hnd) queryLocalInterface;
            } else {
                bcdVar = new bcd(readStrongBinder, "com.google.android.gms.cast.framework.ISession", (byte) 3);
            }
        }
        T.recycle();
        return bcdVar;
    }

    public final uue c0(ix7 ix7Var, qid qidVar, int i, int i2) {
        uue bcdVar;
        Parcel R = R();
        itd.d(R, ix7Var);
        itd.d(R, qidVar);
        R.writeInt(i);
        R.writeInt(i2);
        R.writeInt(0);
        R.writeLong(2097152L);
        R.writeInt(5);
        R.writeInt(333);
        R.writeInt(10000);
        Parcel T = T(R, 6);
        IBinder readStrongBinder = T.readStrongBinder();
        int i3 = fpe.b;
        if (readStrongBinder == null) {
            bcdVar = 0;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.media.internal.IFetchBitmapTask");
            if (queryLocalInterface instanceof uue) {
                bcdVar = (uue) queryLocalInterface;
            } else {
                bcdVar = new bcd(readStrongBinder, "com.google.android.gms.cast.framework.media.internal.IFetchBitmapTask", (byte) 3);
            }
        }
        T.recycle();
        return bcdVar;
    }

    public final uue d0(ix7 ix7Var, ix7 ix7Var2, qid qidVar, int i, int i2) {
        uue bcdVar;
        Parcel R = R();
        itd.d(R, ix7Var);
        itd.d(R, ix7Var2);
        itd.d(R, qidVar);
        R.writeInt(i);
        R.writeInt(i2);
        R.writeInt(0);
        R.writeLong(2097152L);
        R.writeInt(5);
        R.writeInt(333);
        R.writeInt(10000);
        Parcel T = T(R, 7);
        IBinder readStrongBinder = T.readStrongBinder();
        int i3 = fpe.b;
        if (readStrongBinder == null) {
            bcdVar = 0;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.media.internal.IFetchBitmapTask");
            if (queryLocalInterface instanceof uue) {
                bcdVar = (uue) queryLocalInterface;
            } else {
                bcdVar = new bcd(readStrongBinder, "com.google.android.gms.cast.framework.media.internal.IFetchBitmapTask", (byte) 3);
            }
        }
        T.recycle();
        return bcdVar;
    }
}
