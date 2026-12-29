package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
public final class rdg extends i5g {
    public final ieg Z(cf1 cf1Var, pr5 pr5Var, xbg xbgVar) {
        ieg i5gVar;
        Parcel R = R();
        jmg.c(R, cf1Var);
        jmg.d(R, pr5Var);
        jmg.d(R, xbgVar);
        Parcel T = T(R, 3);
        IBinder readStrongBinder = T.readStrongBinder();
        int i = ceg.b;
        if (readStrongBinder == null) {
            i5gVar = 0;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.ICastSession");
            if (queryLocalInterface instanceof ieg) {
                i5gVar = (ieg) queryLocalInterface;
            } else {
                i5gVar = new i5g(readStrongBinder, "com.google.android.gms.cast.framework.ICastSession", (byte) 3);
            }
        }
        T.recycle();
        return i5gVar;
    }

    public final qfg a0(u08 u08Var, pr5 pr5Var, pr5 pr5Var2) {
        qfg i5gVar;
        Parcel R = R();
        jmg.d(R, u08Var);
        jmg.d(R, pr5Var);
        jmg.d(R, pr5Var2);
        Parcel T = T(R, 5);
        IBinder readStrongBinder = T.readStrongBinder();
        int i = hfg.b;
        if (readStrongBinder == null) {
            i5gVar = 0;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.IReconnectionService");
            if (queryLocalInterface instanceof qfg) {
                i5gVar = (qfg) queryLocalInterface;
            } else {
                i5gVar = new i5g(readStrongBinder, "com.google.android.gms.cast.framework.IReconnectionService", (byte) 3);
            }
        }
        T.recycle();
        return i5gVar;
    }

    public final jgg b0(String str, String str2, xbg xbgVar) {
        jgg i5gVar;
        Parcel R = R();
        R.writeString(str);
        R.writeString(str2);
        jmg.d(R, xbgVar);
        Parcel T = T(R, 2);
        IBinder readStrongBinder = T.readStrongBinder();
        int i = fgg.b;
        if (readStrongBinder == null) {
            i5gVar = 0;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.ISession");
            if (queryLocalInterface instanceof jgg) {
                i5gVar = (jgg) queryLocalInterface;
            } else {
                i5gVar = new i5g(readStrongBinder, "com.google.android.gms.cast.framework.ISession", (byte) 3);
            }
        }
        T.recycle();
        return i5gVar;
    }

    public final snh c0(u08 u08Var, xbg xbgVar, int i, int i2) {
        snh i5gVar;
        Parcel R = R();
        jmg.d(R, u08Var);
        jmg.d(R, xbgVar);
        R.writeInt(i);
        R.writeInt(i2);
        R.writeInt(0);
        R.writeLong(2097152L);
        R.writeInt(5);
        R.writeInt(333);
        R.writeInt(10000);
        Parcel T = T(R, 6);
        IBinder readStrongBinder = T.readStrongBinder();
        int i3 = eih.b;
        if (readStrongBinder == null) {
            i5gVar = 0;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.media.internal.IFetchBitmapTask");
            if (queryLocalInterface instanceof snh) {
                i5gVar = (snh) queryLocalInterface;
            } else {
                i5gVar = new i5g(readStrongBinder, "com.google.android.gms.cast.framework.media.internal.IFetchBitmapTask", (byte) 3);
            }
        }
        T.recycle();
        return i5gVar;
    }

    public final snh d0(u08 u08Var, u08 u08Var2, xbg xbgVar, int i, int i2) {
        snh i5gVar;
        Parcel R = R();
        jmg.d(R, u08Var);
        jmg.d(R, u08Var2);
        jmg.d(R, xbgVar);
        R.writeInt(i);
        R.writeInt(i2);
        R.writeInt(0);
        R.writeLong(2097152L);
        R.writeInt(5);
        R.writeInt(333);
        R.writeInt(10000);
        Parcel T = T(R, 7);
        IBinder readStrongBinder = T.readStrongBinder();
        int i3 = eih.b;
        if (readStrongBinder == null) {
            i5gVar = 0;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.media.internal.IFetchBitmapTask");
            if (queryLocalInterface instanceof snh) {
                i5gVar = (snh) queryLocalInterface;
            } else {
                i5gVar = new i5g(readStrongBinder, "com.google.android.gms.cast.framework.media.internal.IFetchBitmapTask", (byte) 3);
            }
        }
        T.recycle();
        return i5gVar;
    }
}
