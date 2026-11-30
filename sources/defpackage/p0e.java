package defpackage;

import android.os.IBinder;
import android.os.IInterface;
public final class p0e implements IInterface {
    public final IBinder a;

    public p0e(IBinder iBinder) {
        this.a = iBinder;
    }

    @Override
    public final IBinder asBinder() {
        return this.a;
    }
}
