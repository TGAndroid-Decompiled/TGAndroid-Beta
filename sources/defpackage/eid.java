package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
public final class eid implements IInterface {
    public final IBinder a;

    public eid(IBinder iBinder) {
        this.a = iBinder;
    }

    public final void a(n0e n0eVar, yy4 yy4Var) {
        Parcel obtain = Parcel.obtain();
        Parcel obtain2 = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("com.google.android.gms.common.internal.IGmsServiceBroker");
            obtain.writeStrongBinder(n0eVar);
            obtain.writeInt(1);
            zcf.a(yy4Var, obtain, 0);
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
