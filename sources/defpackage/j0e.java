package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
public final class j0e extends yrd {
    public final a1e Z(qg1 qg1Var, lx5 lx5Var, pyd pydVar) {
        a1e yrdVar;
        Parcel R = R();
        a9e.c(R, qg1Var);
        a9e.d(R, lx5Var);
        a9e.d(R, pydVar);
        Parcel T = T(R, 3);
        IBinder readStrongBinder = T.readStrongBinder();
        int i = u0e.b;
        if (readStrongBinder == null) {
            yrdVar = 0;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.ICastSession");
            if (queryLocalInterface instanceof a1e) {
                yrdVar = (a1e) queryLocalInterface;
            } else {
                yrdVar = new yrd(readStrongBinder, "com.google.android.gms.cast.framework.ICastSession", (byte) 3);
            }
        }
        T.recycle();
        return yrdVar;
    }

    public final h2e a0(a78 a78Var, lx5 lx5Var, lx5 lx5Var2) {
        h2e yrdVar;
        Parcel R = R();
        a9e.d(R, a78Var);
        a9e.d(R, lx5Var);
        a9e.d(R, lx5Var2);
        Parcel T = T(R, 5);
        IBinder readStrongBinder = T.readStrongBinder();
        int i = y1e.b;
        if (readStrongBinder == null) {
            yrdVar = 0;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.IReconnectionService");
            if (queryLocalInterface instanceof h2e) {
                yrdVar = (h2e) queryLocalInterface;
            } else {
                yrdVar = new yrd(readStrongBinder, "com.google.android.gms.cast.framework.IReconnectionService", (byte) 3);
            }
        }
        T.recycle();
        return yrdVar;
    }

    public final a3e b0(String str, String str2, pyd pydVar) {
        a3e yrdVar;
        Parcel R = R();
        R.writeString(str);
        R.writeString(str2);
        a9e.d(R, pydVar);
        Parcel T = T(R, 2);
        IBinder readStrongBinder = T.readStrongBinder();
        int i = w2e.b;
        if (readStrongBinder == null) {
            yrdVar = 0;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.ISession");
            if (queryLocalInterface instanceof a3e) {
                yrdVar = (a3e) queryLocalInterface;
            } else {
                yrdVar = new yrd(readStrongBinder, "com.google.android.gms.cast.framework.ISession", (byte) 3);
            }
        }
        T.recycle();
        return yrdVar;
    }

    public final laf c0(a78 a78Var, pyd pydVar, int i, int i2) {
        laf yrdVar;
        Parcel R = R();
        a9e.d(R, a78Var);
        a9e.d(R, pydVar);
        R.writeInt(i);
        R.writeInt(i2);
        R.writeInt(0);
        R.writeLong(2097152L);
        R.writeInt(5);
        R.writeInt(333);
        R.writeInt(10000);
        Parcel T = T(R, 6);
        IBinder readStrongBinder = T.readStrongBinder();
        int i3 = x4f.b;
        if (readStrongBinder == null) {
            yrdVar = 0;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.media.internal.IFetchBitmapTask");
            if (queryLocalInterface instanceof laf) {
                yrdVar = (laf) queryLocalInterface;
            } else {
                yrdVar = new yrd(readStrongBinder, "com.google.android.gms.cast.framework.media.internal.IFetchBitmapTask", (byte) 3);
            }
        }
        T.recycle();
        return yrdVar;
    }

    public final laf d0(a78 a78Var, a78 a78Var2, pyd pydVar, int i, int i2) {
        laf yrdVar;
        Parcel R = R();
        a9e.d(R, a78Var);
        a9e.d(R, a78Var2);
        a9e.d(R, pydVar);
        R.writeInt(i);
        R.writeInt(i2);
        R.writeInt(0);
        R.writeLong(2097152L);
        R.writeInt(5);
        R.writeInt(333);
        R.writeInt(10000);
        Parcel T = T(R, 7);
        IBinder readStrongBinder = T.readStrongBinder();
        int i3 = x4f.b;
        if (readStrongBinder == null) {
            yrdVar = 0;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.media.internal.IFetchBitmapTask");
            if (queryLocalInterface instanceof laf) {
                yrdVar = (laf) queryLocalInterface;
            } else {
                yrdVar = new yrd(readStrongBinder, "com.google.android.gms.cast.framework.media.internal.IFetchBitmapTask", (byte) 3);
            }
        }
        T.recycle();
        return yrdVar;
    }
}
