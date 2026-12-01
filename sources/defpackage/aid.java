package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
public final class aid extends o9d {
    public final rid Z(zd1 zd1Var, ao5 ao5Var, dgd dgdVar) {
        rid o9dVar;
        Parcel R = R();
        tqd.c(R, zd1Var);
        tqd.d(R, ao5Var);
        tqd.d(R, dgdVar);
        Parcel T = T(R, 3);
        IBinder readStrongBinder = T.readStrongBinder();
        int i = lid.b;
        if (readStrongBinder == null) {
            o9dVar = 0;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.ICastSession");
            if (queryLocalInterface instanceof rid) {
                o9dVar = (rid) queryLocalInterface;
            } else {
                o9dVar = new o9d(readStrongBinder, "com.google.android.gms.cast.framework.ICastSession", (byte) 3);
            }
        }
        T.recycle();
        return o9dVar;
    }

    public final zjd a0(jv7 jv7Var, ao5 ao5Var, ao5 ao5Var2) {
        zjd o9dVar;
        Parcel R = R();
        tqd.d(R, jv7Var);
        tqd.d(R, ao5Var);
        tqd.d(R, ao5Var2);
        Parcel T = T(R, 5);
        IBinder readStrongBinder = T.readStrongBinder();
        int i = qjd.b;
        if (readStrongBinder == null) {
            o9dVar = 0;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.IReconnectionService");
            if (queryLocalInterface instanceof zjd) {
                o9dVar = (zjd) queryLocalInterface;
            } else {
                o9dVar = new o9d(readStrongBinder, "com.google.android.gms.cast.framework.IReconnectionService", (byte) 3);
            }
        }
        T.recycle();
        return o9dVar;
    }

    public final skd b0(String str, String str2, dgd dgdVar) {
        skd o9dVar;
        Parcel R = R();
        R.writeString(str);
        R.writeString(str2);
        tqd.d(R, dgdVar);
        Parcel T = T(R, 2);
        IBinder readStrongBinder = T.readStrongBinder();
        int i = okd.b;
        if (readStrongBinder == null) {
            o9dVar = 0;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.ISession");
            if (queryLocalInterface instanceof skd) {
                o9dVar = (skd) queryLocalInterface;
            } else {
                o9dVar = new o9d(readStrongBinder, "com.google.android.gms.cast.framework.ISession", (byte) 3);
            }
        }
        T.recycle();
        return o9dVar;
    }

    public final gse c0(jv7 jv7Var, dgd dgdVar, int i, int i2) {
        gse o9dVar;
        Parcel R = R();
        tqd.d(R, jv7Var);
        tqd.d(R, dgdVar);
        R.writeInt(i);
        R.writeInt(i2);
        R.writeInt(0);
        R.writeLong(2097152L);
        R.writeInt(5);
        R.writeInt(333);
        R.writeInt(10000);
        Parcel T = T(R, 6);
        IBinder readStrongBinder = T.readStrongBinder();
        int i3 = sme.b;
        if (readStrongBinder == null) {
            o9dVar = 0;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.media.internal.IFetchBitmapTask");
            if (queryLocalInterface instanceof gse) {
                o9dVar = (gse) queryLocalInterface;
            } else {
                o9dVar = new o9d(readStrongBinder, "com.google.android.gms.cast.framework.media.internal.IFetchBitmapTask", (byte) 3);
            }
        }
        T.recycle();
        return o9dVar;
    }

    public final gse d0(jv7 jv7Var, jv7 jv7Var2, dgd dgdVar, int i, int i2) {
        gse o9dVar;
        Parcel R = R();
        tqd.d(R, jv7Var);
        tqd.d(R, jv7Var2);
        tqd.d(R, dgdVar);
        R.writeInt(i);
        R.writeInt(i2);
        R.writeInt(0);
        R.writeLong(2097152L);
        R.writeInt(5);
        R.writeInt(333);
        R.writeInt(10000);
        Parcel T = T(R, 7);
        IBinder readStrongBinder = T.readStrongBinder();
        int i3 = sme.b;
        if (readStrongBinder == null) {
            o9dVar = 0;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.media.internal.IFetchBitmapTask");
            if (queryLocalInterface instanceof gse) {
                o9dVar = (gse) queryLocalInterface;
            } else {
                o9dVar = new o9d(readStrongBinder, "com.google.android.gms.cast.framework.media.internal.IFetchBitmapTask", (byte) 3);
            }
        }
        T.recycle();
        return o9dVar;
    }
}
