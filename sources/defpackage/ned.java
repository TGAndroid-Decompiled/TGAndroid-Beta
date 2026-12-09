package defpackage;

import android.os.IBinder;
import android.os.IInterface;
public final class ned implements red, IInterface {
    public final IBinder a;

    public ned(IBinder iBinder) {
        this.a = iBinder;
    }

    @Override
    public final IBinder asBinder() {
        return this.a;
    }
}
