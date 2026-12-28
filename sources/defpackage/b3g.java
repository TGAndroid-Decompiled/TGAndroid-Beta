package defpackage;

import android.os.IBinder;
import android.os.IInterface;
public final class b3g implements f3g, IInterface {
    public final IBinder a;

    public b3g(IBinder iBinder) {
        this.a = iBinder;
    }

    @Override
    public final IBinder asBinder() {
        return this.a;
    }
}
