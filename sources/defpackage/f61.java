package defpackage;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import java.util.List;
public final class f61 extends Binder {
    public final b16 a;

    public f61(List list) {
        this.a = b16.q(list);
    }

    public static b16 a(IBinder iBinder) {
        int readInt;
        if (iBinder instanceof f61) {
            return ((f61) iBinder).a;
        }
        z06 p = b16.p();
        int i = 0;
        int i2 = 1;
        while (i2 != 0) {
            Parcel obtain = Parcel.obtain();
            Parcel obtain2 = Parcel.obtain();
            try {
                obtain.writeInt(i);
                try {
                    iBinder.transact(1, obtain, obtain2, 0);
                    while (true) {
                        readInt = obtain2.readInt();
                        if (readInt == 1) {
                            Bundle readBundle = obtain2.readBundle();
                            readBundle.getClass();
                            p.c(readBundle);
                            i++;
                        }
                    }
                    obtain2.recycle();
                    obtain.recycle();
                    i2 = readInt;
                } catch (RemoteException e) {
                    throw new RuntimeException(e);
                }
            } catch (Throwable th) {
                obtain2.recycle();
                obtain.recycle();
                throw th;
            }
        }
        return p.g();
    }

    @Override
    public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
        if (i != 1) {
            return super.onTransact(i, parcel, parcel2, i2);
        }
        int i3 = 0;
        if (parcel2 == null) {
            return false;
        }
        b16 b16Var = this.a;
        int size = b16Var.size();
        int readInt = parcel.readInt();
        while (true) {
            if (readInt < size) {
                if (parcel2.dataSize() < r81.a) {
                    parcel2.writeInt(1);
                    parcel2.writeBundle((Bundle) b16Var.get(readInt));
                    readInt++;
                } else {
                    i3 = 2;
                    break;
                }
            } else {
                break;
            }
        }
        parcel2.writeInt(i3);
        return true;
    }
}
