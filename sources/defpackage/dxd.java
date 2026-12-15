package defpackage;

import android.os.IBinder;
import android.os.IInterface;
public final class dxd implements w8e, IInterface {
    public final IBinder a;

    public dxd(IBinder iBinder) {
        this.a = iBinder;
    }

    @Override
    public final IBinder asBinder() {
        return this.a;
    }
}
