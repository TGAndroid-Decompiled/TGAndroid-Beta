package defpackage;

import android.os.IBinder;
import android.os.IInterface;
public final class mud implements e6e, IInterface {
    public final IBinder a;

    public mud(IBinder iBinder) {
        this.a = iBinder;
    }

    @Override
    public final IBinder asBinder() {
        return this.a;
    }
}
