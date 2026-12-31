package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
public final class glg extends ycg {
    public final xlg Z(ne1 ne1Var, jo5 jo5Var, mjg mjgVar) {
        xlg ycgVar;
        Parcel R = R();
        ytg.c(R, ne1Var);
        ytg.d(R, jo5Var);
        ytg.d(R, mjgVar);
        Parcel T = T(R, 3);
        IBinder readStrongBinder = T.readStrongBinder();
        int i = rlg.b;
        if (readStrongBinder == null) {
            ycgVar = 0;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.ICastSession");
            if (queryLocalInterface instanceof xlg) {
                ycgVar = (xlg) queryLocalInterface;
            } else {
                ycgVar = new ycg(readStrongBinder, "com.google.android.gms.cast.framework.ICastSession", (byte) 3);
            }
        }
        T.recycle();
        return ycgVar;
    }

    public final fng a0(nw7 nw7Var, jo5 jo5Var, jo5 jo5Var2) {
        fng ycgVar;
        Parcel R = R();
        ytg.d(R, nw7Var);
        ytg.d(R, jo5Var);
        ytg.d(R, jo5Var2);
        Parcel T = T(R, 5);
        IBinder readStrongBinder = T.readStrongBinder();
        int i = wmg.b;
        if (readStrongBinder == null) {
            ycgVar = 0;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.IReconnectionService");
            if (queryLocalInterface instanceof fng) {
                ycgVar = (fng) queryLocalInterface;
            } else {
                ycgVar = new ycg(readStrongBinder, "com.google.android.gms.cast.framework.IReconnectionService", (byte) 3);
            }
        }
        T.recycle();
        return ycgVar;
    }

    public final yng b0(String str, String str2, mjg mjgVar) {
        yng ycgVar;
        Parcel R = R();
        R.writeString(str);
        R.writeString(str2);
        ytg.d(R, mjgVar);
        Parcel T = T(R, 2);
        IBinder readStrongBinder = T.readStrongBinder();
        int i = ung.b;
        if (readStrongBinder == null) {
            ycgVar = 0;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.ISession");
            if (queryLocalInterface instanceof yng) {
                ycgVar = (yng) queryLocalInterface;
            } else {
                ycgVar = new ycg(readStrongBinder, "com.google.android.gms.cast.framework.ISession", (byte) 3);
            }
        }
        T.recycle();
        return ycgVar;
    }

    public final gvh c0(nw7 nw7Var, mjg mjgVar, int i, int i2) {
        gvh ycgVar;
        Parcel R = R();
        ytg.d(R, nw7Var);
        ytg.d(R, mjgVar);
        R.writeInt(i);
        R.writeInt(i2);
        R.writeInt(0);
        R.writeLong(2097152L);
        R.writeInt(5);
        R.writeInt(333);
        R.writeInt(10000);
        Parcel T = T(R, 6);
        IBinder readStrongBinder = T.readStrongBinder();
        int i3 = sph.b;
        if (readStrongBinder == null) {
            ycgVar = 0;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.media.internal.IFetchBitmapTask");
            if (queryLocalInterface instanceof gvh) {
                ycgVar = (gvh) queryLocalInterface;
            } else {
                ycgVar = new ycg(readStrongBinder, "com.google.android.gms.cast.framework.media.internal.IFetchBitmapTask", (byte) 3);
            }
        }
        T.recycle();
        return ycgVar;
    }

    public final gvh d0(nw7 nw7Var, nw7 nw7Var2, mjg mjgVar, int i, int i2) {
        gvh ycgVar;
        Parcel R = R();
        ytg.d(R, nw7Var);
        ytg.d(R, nw7Var2);
        ytg.d(R, mjgVar);
        R.writeInt(i);
        R.writeInt(i2);
        R.writeInt(0);
        R.writeLong(2097152L);
        R.writeInt(5);
        R.writeInt(333);
        R.writeInt(10000);
        Parcel T = T(R, 7);
        IBinder readStrongBinder = T.readStrongBinder();
        int i3 = sph.b;
        if (readStrongBinder == null) {
            ycgVar = 0;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.media.internal.IFetchBitmapTask");
            if (queryLocalInterface instanceof gvh) {
                ycgVar = (gvh) queryLocalInterface;
            } else {
                ycgVar = new ycg(readStrongBinder, "com.google.android.gms.cast.framework.media.internal.IFetchBitmapTask", (byte) 3);
            }
        }
        T.recycle();
        return ycgVar;
    }
}
