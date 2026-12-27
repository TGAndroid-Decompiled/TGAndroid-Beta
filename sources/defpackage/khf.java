package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
public final class khf implements IInterface {
    public final IBinder a;

    public khf(IBinder iBinder) {
        this.a = iBinder;
    }

    public final void a(lzf lzfVar, z45 z45Var) {
        Parcel obtain = Parcel.obtain();
        Parcel obtain2 = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("com.google.android.gms.common.internal.IGmsServiceBroker");
            obtain.writeStrongBinder(lzfVar);
            obtain.writeInt(1);
            vbh.a(z45Var, obtain, 0);
            this.a.transact(46, obtain, obtain2, 0);
            obtain2.readException();
        } finally {
            obtain2.recycle();
            obtain.recycle();
        }
    }

    @Override
    public final IBinder asBinder() {
        return this.a;
    }
}
