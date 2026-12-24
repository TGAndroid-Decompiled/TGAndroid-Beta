package defpackage;

import android.os.IBinder;
import android.os.IInterface;
public final class v4f implements IInterface {
    public final IBinder a;

    public v4f(IBinder iBinder) {
        this.a = iBinder;
    }

    @Override
    public final IBinder asBinder() {
        return this.a;
    }
}
