package defpackage;

import android.os.IBinder;
import android.os.IInterface;
public final class udd implements ydd, IInterface {
    public final IBinder a;

    public udd(IBinder iBinder) {
        this.a = iBinder;
    }

    @Override
    public final IBinder asBinder() {
        return this.a;
    }
}
