package defpackage;

import android.os.IBinder;
import android.os.IInterface;
public final class c1e implements IInterface {
    public final IBinder a;

    public c1e(IBinder iBinder) {
        this.a = iBinder;
    }

    @Override
    public final IBinder asBinder() {
        return this.a;
    }
}
