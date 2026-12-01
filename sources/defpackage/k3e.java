package defpackage;

import android.os.IBinder;
import android.os.IInterface;
public final class k3e implements IInterface {
    public final IBinder a;

    public k3e(IBinder iBinder) {
        this.a = iBinder;
    }

    @Override
    public final IBinder asBinder() {
        return this.a;
    }
}
