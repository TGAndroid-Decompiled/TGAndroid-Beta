package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
public final class qjf extends ebf {
    public final hkf Z(kg1 kg1Var, cx5 cx5Var, whf whfVar) {
        hkf ebfVar;
        Parcel R = R();
        hsf.c(R, kg1Var);
        hsf.d(R, cx5Var);
        hsf.d(R, whfVar);
        Parcel T = T(R, 3);
        IBinder readStrongBinder = T.readStrongBinder();
        int i = bkf.b;
        if (readStrongBinder == null) {
            ebfVar = 0;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.ICastSession");
            if (queryLocalInterface instanceof hkf) {
                ebfVar = (hkf) queryLocalInterface;
            } else {
                ebfVar = new ebf(readStrongBinder, "com.google.android.gms.cast.framework.ICastSession", (byte) 3);
            }
        }
        T.recycle();
        return ebfVar;
    }

    public final olf a0(v68 v68Var, cx5 cx5Var, cx5 cx5Var2) {
        olf ebfVar;
        Parcel R = R();
        hsf.d(R, v68Var);
        hsf.d(R, cx5Var);
        hsf.d(R, cx5Var2);
        Parcel T = T(R, 5);
        IBinder readStrongBinder = T.readStrongBinder();
        int i = flf.b;
        if (readStrongBinder == null) {
            ebfVar = 0;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.IReconnectionService");
            if (queryLocalInterface instanceof olf) {
                ebfVar = (olf) queryLocalInterface;
            } else {
                ebfVar = new ebf(readStrongBinder, "com.google.android.gms.cast.framework.IReconnectionService", (byte) 3);
            }
        }
        T.recycle();
        return ebfVar;
    }

    public final hmf b0(String str, String str2, whf whfVar) {
        hmf ebfVar;
        Parcel R = R();
        R.writeString(str);
        R.writeString(str2);
        hsf.d(R, whfVar);
        Parcel T = T(R, 2);
        IBinder readStrongBinder = T.readStrongBinder();
        int i = dmf.b;
        if (readStrongBinder == null) {
            ebfVar = 0;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.ISession");
            if (queryLocalInterface instanceof hmf) {
                ebfVar = (hmf) queryLocalInterface;
            } else {
                ebfVar = new ebf(readStrongBinder, "com.google.android.gms.cast.framework.ISession", (byte) 3);
            }
        }
        T.recycle();
        return ebfVar;
    }

    public final rtg c0(v68 v68Var, whf whfVar, int i, int i2) {
        rtg ebfVar;
        Parcel R = R();
        hsf.d(R, v68Var);
        hsf.d(R, whfVar);
        R.writeInt(i);
        R.writeInt(i2);
        R.writeInt(0);
        R.writeLong(2097152L);
        R.writeInt(5);
        R.writeInt(333);
        R.writeInt(10000);
        Parcel T = T(R, 6);
        IBinder readStrongBinder = T.readStrongBinder();
        int i3 = dog.b;
        if (readStrongBinder == null) {
            ebfVar = 0;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.media.internal.IFetchBitmapTask");
            if (queryLocalInterface instanceof rtg) {
                ebfVar = (rtg) queryLocalInterface;
            } else {
                ebfVar = new ebf(readStrongBinder, "com.google.android.gms.cast.framework.media.internal.IFetchBitmapTask", (byte) 3);
            }
        }
        T.recycle();
        return ebfVar;
    }

    public final rtg d0(v68 v68Var, v68 v68Var2, whf whfVar, int i, int i2) {
        rtg ebfVar;
        Parcel R = R();
        hsf.d(R, v68Var);
        hsf.d(R, v68Var2);
        hsf.d(R, whfVar);
        R.writeInt(i);
        R.writeInt(i2);
        R.writeInt(0);
        R.writeLong(2097152L);
        R.writeInt(5);
        R.writeInt(333);
        R.writeInt(10000);
        Parcel T = T(R, 7);
        IBinder readStrongBinder = T.readStrongBinder();
        int i3 = dog.b;
        if (readStrongBinder == null) {
            ebfVar = 0;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.media.internal.IFetchBitmapTask");
            if (queryLocalInterface instanceof rtg) {
                ebfVar = (rtg) queryLocalInterface;
            } else {
                ebfVar = new ebf(readStrongBinder, "com.google.android.gms.cast.framework.media.internal.IFetchBitmapTask", (byte) 3);
            }
        }
        T.recycle();
        return ebfVar;
    }
}
