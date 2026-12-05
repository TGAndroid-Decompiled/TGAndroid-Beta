package defpackage;

import android.os.IBinder;
import android.os.IInterface;
public final class hud implements z5e, IInterface {
    public final IBinder a;

    public hud(IBinder iBinder) {
        this.a = iBinder;
    }

    @Override
    public final IBinder asBinder() {
        return this.a;
    }
}
