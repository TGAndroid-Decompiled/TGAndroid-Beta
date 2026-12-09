package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
public final class mld extends add {
    public final dmd Z(we1 we1Var, nq5 nq5Var, pjd pjdVar) {
        dmd addVar;
        Parcel R = R();
        fud.c(R, we1Var);
        fud.d(R, nq5Var);
        fud.d(R, pjdVar);
        Parcel T = T(R, 3);
        IBinder readStrongBinder = T.readStrongBinder();
        int i = xld.b;
        if (readStrongBinder == null) {
            addVar = 0;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.ICastSession");
            if (queryLocalInterface instanceof dmd) {
                addVar = (dmd) queryLocalInterface;
            } else {
                addVar = new add(readStrongBinder, "com.google.android.gms.cast.framework.ICastSession", (byte) 3);
            }
        }
        T.recycle();
        return addVar;
    }

    public final mnd a0(uy7 uy7Var, nq5 nq5Var, nq5 nq5Var2) {
        mnd addVar;
        Parcel R = R();
        fud.d(R, uy7Var);
        fud.d(R, nq5Var);
        fud.d(R, nq5Var2);
        Parcel T = T(R, 5);
        IBinder readStrongBinder = T.readStrongBinder();
        int i = dnd.b;
        if (readStrongBinder == null) {
            addVar = 0;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.IReconnectionService");
            if (queryLocalInterface instanceof mnd) {
                addVar = (mnd) queryLocalInterface;
            } else {
                addVar = new add(readStrongBinder, "com.google.android.gms.cast.framework.IReconnectionService", (byte) 3);
            }
        }
        T.recycle();
        return addVar;
    }

    public final fod b0(String str, String str2, pjd pjdVar) {
        fod addVar;
        Parcel R = R();
        R.writeString(str);
        R.writeString(str2);
        fud.d(R, pjdVar);
        Parcel T = T(R, 2);
        IBinder readStrongBinder = T.readStrongBinder();
        int i = bod.b;
        if (readStrongBinder == null) {
            addVar = 0;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.ISession");
            if (queryLocalInterface instanceof fod) {
                addVar = (fod) queryLocalInterface;
            } else {
                addVar = new add(readStrongBinder, "com.google.android.gms.cast.framework.ISession", (byte) 3);
            }
        }
        T.recycle();
        return addVar;
    }

    public final sve c0(uy7 uy7Var, pjd pjdVar, int i, int i2) {
        sve addVar;
        Parcel R = R();
        fud.d(R, uy7Var);
        fud.d(R, pjdVar);
        R.writeInt(i);
        R.writeInt(i2);
        R.writeInt(0);
        R.writeLong(2097152L);
        R.writeInt(5);
        R.writeInt(333);
        R.writeInt(10000);
        Parcel T = T(R, 6);
        IBinder readStrongBinder = T.readStrongBinder();
        int i3 = eqe.b;
        if (readStrongBinder == null) {
            addVar = 0;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.media.internal.IFetchBitmapTask");
            if (queryLocalInterface instanceof sve) {
                addVar = (sve) queryLocalInterface;
            } else {
                addVar = new add(readStrongBinder, "com.google.android.gms.cast.framework.media.internal.IFetchBitmapTask", (byte) 3);
            }
        }
        T.recycle();
        return addVar;
    }

    public final sve d0(uy7 uy7Var, uy7 uy7Var2, pjd pjdVar, int i, int i2) {
        sve addVar;
        Parcel R = R();
        fud.d(R, uy7Var);
        fud.d(R, uy7Var2);
        fud.d(R, pjdVar);
        R.writeInt(i);
        R.writeInt(i2);
        R.writeInt(0);
        R.writeLong(2097152L);
        R.writeInt(5);
        R.writeInt(333);
        R.writeInt(10000);
        Parcel T = T(R, 7);
        IBinder readStrongBinder = T.readStrongBinder();
        int i3 = eqe.b;
        if (readStrongBinder == null) {
            addVar = 0;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.media.internal.IFetchBitmapTask");
            if (queryLocalInterface instanceof sve) {
                addVar = (sve) queryLocalInterface;
            } else {
                addVar = new add(readStrongBinder, "com.google.android.gms.cast.framework.media.internal.IFetchBitmapTask", (byte) 3);
            }
        }
        T.recycle();
        return addVar;
    }
}
