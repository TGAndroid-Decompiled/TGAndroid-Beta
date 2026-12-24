package defpackage;

import android.os.IBinder;
import android.os.IInterface;
public final class i5g implements IInterface {
    public final IBinder a;

    public i5g(IBinder iBinder) {
        this.a = iBinder;
    }

    @Override
    public final IBinder asBinder() {
        return this.a;
    }
}
