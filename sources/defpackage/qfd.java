package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
public final class qfd extends e7d {
    public final hgd Z(me1 me1Var, um5 um5Var, tdd tddVar) {
        hgd e7dVar;
        Parcel R = R();
        jod.c(R, me1Var);
        jod.d(R, um5Var);
        jod.d(R, tddVar);
        Parcel T = T(R, 3);
        IBinder readStrongBinder = T.readStrongBinder();
        int i = bgd.b;
        if (readStrongBinder == null) {
            e7dVar = 0;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.ICastSession");
            if (queryLocalInterface instanceof hgd) {
                e7dVar = (hgd) queryLocalInterface;
            } else {
                e7dVar = new e7d(readStrongBinder, "com.google.android.gms.cast.framework.ICastSession", (byte) 3);
            }
        }
        T.recycle();
        return e7dVar;
    }

    public final phd a0(gt7 gt7Var, um5 um5Var, um5 um5Var2) {
        phd e7dVar;
        Parcel R = R();
        jod.d(R, gt7Var);
        jod.d(R, um5Var);
        jod.d(R, um5Var2);
        Parcel T = T(R, 5);
        IBinder readStrongBinder = T.readStrongBinder();
        int i = ghd.b;
        if (readStrongBinder == null) {
            e7dVar = 0;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.IReconnectionService");
            if (queryLocalInterface instanceof phd) {
                e7dVar = (phd) queryLocalInterface;
            } else {
                e7dVar = new e7d(readStrongBinder, "com.google.android.gms.cast.framework.IReconnectionService", (byte) 3);
            }
        }
        T.recycle();
        return e7dVar;
    }

    public final iid b0(String str, String str2, tdd tddVar) {
        iid e7dVar;
        Parcel R = R();
        R.writeString(str);
        R.writeString(str2);
        jod.d(R, tddVar);
        Parcel T = T(R, 2);
        IBinder readStrongBinder = T.readStrongBinder();
        int i = eid.b;
        if (readStrongBinder == null) {
            e7dVar = 0;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.ISession");
            if (queryLocalInterface instanceof iid) {
                e7dVar = (iid) queryLocalInterface;
            } else {
                e7dVar = new e7d(readStrongBinder, "com.google.android.gms.cast.framework.ISession", (byte) 3);
            }
        }
        T.recycle();
        return e7dVar;
    }

    public final xpe c0(gt7 gt7Var, tdd tddVar, int i, int i2) {
        xpe e7dVar;
        Parcel R = R();
        jod.d(R, gt7Var);
        jod.d(R, tddVar);
        R.writeInt(i);
        R.writeInt(i2);
        R.writeInt(0);
        R.writeLong(2097152L);
        R.writeInt(5);
        R.writeInt(333);
        R.writeInt(10000);
        Parcel T = T(R, 6);
        IBinder readStrongBinder = T.readStrongBinder();
        int i3 = jke.b;
        if (readStrongBinder == null) {
            e7dVar = 0;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.media.internal.IFetchBitmapTask");
            if (queryLocalInterface instanceof xpe) {
                e7dVar = (xpe) queryLocalInterface;
            } else {
                e7dVar = new e7d(readStrongBinder, "com.google.android.gms.cast.framework.media.internal.IFetchBitmapTask", (byte) 3);
            }
        }
        T.recycle();
        return e7dVar;
    }

    public final xpe d0(gt7 gt7Var, gt7 gt7Var2, tdd tddVar, int i, int i2) {
        xpe e7dVar;
        Parcel R = R();
        jod.d(R, gt7Var);
        jod.d(R, gt7Var2);
        jod.d(R, tddVar);
        R.writeInt(i);
        R.writeInt(i2);
        R.writeInt(0);
        R.writeLong(2097152L);
        R.writeInt(5);
        R.writeInt(333);
        R.writeInt(10000);
        Parcel T = T(R, 7);
        IBinder readStrongBinder = T.readStrongBinder();
        int i3 = jke.b;
        if (readStrongBinder == null) {
            e7dVar = 0;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.media.internal.IFetchBitmapTask");
            if (queryLocalInterface instanceof xpe) {
                e7dVar = (xpe) queryLocalInterface;
            } else {
                e7dVar = new e7d(readStrongBinder, "com.google.android.gms.cast.framework.media.internal.IFetchBitmapTask", (byte) 3);
            }
        }
        T.recycle();
        return e7dVar;
    }
}
