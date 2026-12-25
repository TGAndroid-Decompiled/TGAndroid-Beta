package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
public final class azd extends pqd {
    public final rzd Z(og1 og1Var, hx5 hx5Var, gxd gxdVar) {
        rzd pqdVar;
        Parcel R = R();
        r7e.c(R, og1Var);
        r7e.d(R, hx5Var);
        r7e.d(R, gxdVar);
        Parcel T = T(R, 3);
        IBinder readStrongBinder = T.readStrongBinder();
        int i = lzd.b;
        if (readStrongBinder == null) {
            pqdVar = 0;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.ICastSession");
            if (queryLocalInterface instanceof rzd) {
                pqdVar = (rzd) queryLocalInterface;
            } else {
                pqdVar = new pqd(readStrongBinder, "com.google.android.gms.cast.framework.ICastSession", (byte) 3);
            }
        }
        T.recycle();
        return pqdVar;
    }

    public final y0e a0(m68 m68Var, hx5 hx5Var, hx5 hx5Var2) {
        y0e pqdVar;
        Parcel R = R();
        r7e.d(R, m68Var);
        r7e.d(R, hx5Var);
        r7e.d(R, hx5Var2);
        Parcel T = T(R, 5);
        IBinder readStrongBinder = T.readStrongBinder();
        int i = p0e.b;
        if (readStrongBinder == null) {
            pqdVar = 0;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.IReconnectionService");
            if (queryLocalInterface instanceof y0e) {
                pqdVar = (y0e) queryLocalInterface;
            } else {
                pqdVar = new pqd(readStrongBinder, "com.google.android.gms.cast.framework.IReconnectionService", (byte) 3);
            }
        }
        T.recycle();
        return pqdVar;
    }

    public final r1e b0(String str, String str2, gxd gxdVar) {
        r1e pqdVar;
        Parcel R = R();
        R.writeString(str);
        R.writeString(str2);
        r7e.d(R, gxdVar);
        Parcel T = T(R, 2);
        IBinder readStrongBinder = T.readStrongBinder();
        int i = n1e.b;
        if (readStrongBinder == null) {
            pqdVar = 0;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.ISession");
            if (queryLocalInterface instanceof r1e) {
                pqdVar = (r1e) queryLocalInterface;
            } else {
                pqdVar = new pqd(readStrongBinder, "com.google.android.gms.cast.framework.ISession", (byte) 3);
            }
        }
        T.recycle();
        return pqdVar;
    }

    public final c9f c0(m68 m68Var, gxd gxdVar, int i, int i2) {
        c9f pqdVar;
        Parcel R = R();
        r7e.d(R, m68Var);
        r7e.d(R, gxdVar);
        R.writeInt(i);
        R.writeInt(i2);
        R.writeInt(0);
        R.writeLong(2097152L);
        R.writeInt(5);
        R.writeInt(333);
        R.writeInt(10000);
        Parcel T = T(R, 6);
        IBinder readStrongBinder = T.readStrongBinder();
        int i3 = o3f.b;
        if (readStrongBinder == null) {
            pqdVar = 0;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.media.internal.IFetchBitmapTask");
            if (queryLocalInterface instanceof c9f) {
                pqdVar = (c9f) queryLocalInterface;
            } else {
                pqdVar = new pqd(readStrongBinder, "com.google.android.gms.cast.framework.media.internal.IFetchBitmapTask", (byte) 3);
            }
        }
        T.recycle();
        return pqdVar;
    }

    public final c9f d0(m68 m68Var, m68 m68Var2, gxd gxdVar, int i, int i2) {
        c9f pqdVar;
        Parcel R = R();
        r7e.d(R, m68Var);
        r7e.d(R, m68Var2);
        r7e.d(R, gxdVar);
        R.writeInt(i);
        R.writeInt(i2);
        R.writeInt(0);
        R.writeLong(2097152L);
        R.writeInt(5);
        R.writeInt(333);
        R.writeInt(10000);
        Parcel T = T(R, 7);
        IBinder readStrongBinder = T.readStrongBinder();
        int i3 = o3f.b;
        if (readStrongBinder == null) {
            pqdVar = 0;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.media.internal.IFetchBitmapTask");
            if (queryLocalInterface instanceof c9f) {
                pqdVar = (c9f) queryLocalInterface;
            } else {
                pqdVar = new pqd(readStrongBinder, "com.google.android.gms.cast.framework.media.internal.IFetchBitmapTask", (byte) 3);
            }
        }
        T.recycle();
        return pqdVar;
    }
}
