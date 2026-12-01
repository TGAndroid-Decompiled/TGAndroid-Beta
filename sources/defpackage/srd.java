package defpackage;

import android.os.IBinder;
import android.os.IInterface;
public final class srd implements k3e, IInterface {
    public final IBinder a;

    public srd(IBinder iBinder) {
        this.a = iBinder;
    }

    @Override
    public final IBinder asBinder() {
        return this.a;
    }
}
