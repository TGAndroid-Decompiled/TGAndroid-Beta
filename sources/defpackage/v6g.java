package defpackage;

import android.os.IBinder;
import android.os.IInterface;
public final class v6g implements z6g, IInterface {
    public final IBinder a;

    public v6g(IBinder iBinder) {
        this.a = iBinder;
    }

    @Override
    public final IBinder asBinder() {
        return this.a;
    }
}
