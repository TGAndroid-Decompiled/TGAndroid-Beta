package defpackage;

import android.os.IBinder;
import android.os.IInterface;
public final class vjd implements zjd, IInterface {
    public final IBinder a;

    public vjd(IBinder iBinder) {
        this.a = iBinder;
    }

    @Override
    public final IBinder asBinder() {
        return this.a;
    }
}
