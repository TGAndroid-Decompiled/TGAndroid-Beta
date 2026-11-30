package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
public final class efd extends s6d {
    public final vfd Z(nd1 nd1Var, zl5 zl5Var, hdd hddVar) {
        vfd s6dVar;
        Parcel R = R();
        xnd.c(R, nd1Var);
        xnd.d(R, zl5Var);
        xnd.d(R, hddVar);
        Parcel T = T(R, 3);
        IBinder readStrongBinder = T.readStrongBinder();
        int i = pfd.b;
        if (readStrongBinder == null) {
            s6dVar = 0;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.ICastSession");
            if (queryLocalInterface instanceof vfd) {
                s6dVar = (vfd) queryLocalInterface;
            } else {
                s6dVar = new s6d(readStrongBinder, "com.google.android.gms.cast.framework.ICastSession", (byte) 3);
            }
        }
        T.recycle();
        return s6dVar;
    }

    public final dhd a0(ws7 ws7Var, zl5 zl5Var, zl5 zl5Var2) {
        dhd s6dVar;
        Parcel R = R();
        xnd.d(R, ws7Var);
        xnd.d(R, zl5Var);
        xnd.d(R, zl5Var2);
        Parcel T = T(R, 5);
        IBinder readStrongBinder = T.readStrongBinder();
        int i = ugd.b;
        if (readStrongBinder == null) {
            s6dVar = 0;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.IReconnectionService");
            if (queryLocalInterface instanceof dhd) {
                s6dVar = (dhd) queryLocalInterface;
            } else {
                s6dVar = new s6d(readStrongBinder, "com.google.android.gms.cast.framework.IReconnectionService", (byte) 3);
            }
        }
        T.recycle();
        return s6dVar;
    }

    public final whd b0(String str, String str2, hdd hddVar) {
        whd s6dVar;
        Parcel R = R();
        R.writeString(str);
        R.writeString(str2);
        xnd.d(R, hddVar);
        Parcel T = T(R, 2);
        IBinder readStrongBinder = T.readStrongBinder();
        int i = shd.b;
        if (readStrongBinder == null) {
            s6dVar = 0;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.ISession");
            if (queryLocalInterface instanceof whd) {
                s6dVar = (whd) queryLocalInterface;
            } else {
                s6dVar = new s6d(readStrongBinder, "com.google.android.gms.cast.framework.ISession", (byte) 3);
            }
        }
        T.recycle();
        return s6dVar;
    }

    public final lpe c0(ws7 ws7Var, hdd hddVar, int i, int i2) {
        lpe s6dVar;
        Parcel R = R();
        xnd.d(R, ws7Var);
        xnd.d(R, hddVar);
        R.writeInt(i);
        R.writeInt(i2);
        R.writeInt(0);
        R.writeLong(2097152L);
        R.writeInt(5);
        R.writeInt(333);
        R.writeInt(10000);
        Parcel T = T(R, 6);
        IBinder readStrongBinder = T.readStrongBinder();
        int i3 = wje.b;
        if (readStrongBinder == null) {
            s6dVar = 0;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.media.internal.IFetchBitmapTask");
            if (queryLocalInterface instanceof lpe) {
                s6dVar = (lpe) queryLocalInterface;
            } else {
                s6dVar = new s6d(readStrongBinder, "com.google.android.gms.cast.framework.media.internal.IFetchBitmapTask", (byte) 3);
            }
        }
        T.recycle();
        return s6dVar;
    }

    public final lpe d0(ws7 ws7Var, ws7 ws7Var2, hdd hddVar, int i, int i2) {
        lpe s6dVar;
        Parcel R = R();
        xnd.d(R, ws7Var);
        xnd.d(R, ws7Var2);
        xnd.d(R, hddVar);
        R.writeInt(i);
        R.writeInt(i2);
        R.writeInt(0);
        R.writeLong(2097152L);
        R.writeInt(5);
        R.writeInt(333);
        R.writeInt(10000);
        Parcel T = T(R, 7);
        IBinder readStrongBinder = T.readStrongBinder();
        int i3 = wje.b;
        if (readStrongBinder == null) {
            s6dVar = 0;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.media.internal.IFetchBitmapTask");
            if (queryLocalInterface instanceof lpe) {
                s6dVar = (lpe) queryLocalInterface;
            } else {
                s6dVar = new s6d(readStrongBinder, "com.google.android.gms.cast.framework.media.internal.IFetchBitmapTask", (byte) 3);
            }
        }
        T.recycle();
        return s6dVar;
    }
}
