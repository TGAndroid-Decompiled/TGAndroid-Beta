package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
public final class kid implements IInterface {
    public final IBinder a;

    public kid(IBinder iBinder) {
        this.a = iBinder;
    }

    public final void a(r0e r0eVar, ez4 ez4Var) {
        Parcel obtain = Parcel.obtain();
        Parcel obtain2 = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("com.google.android.gms.common.internal.IGmsServiceBroker");
            obtain.writeStrongBinder(r0eVar);
            obtain.writeInt(1);
            fdf.a(ez4Var, obtain, 0);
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
