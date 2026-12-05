package defpackage;

import android.os.IBinder;
import android.os.IInterface;
public final class odd implements sdd, IInterface {
    public final IBinder a;

    public odd(IBinder iBinder) {
        this.a = iBinder;
    }

    @Override
    public final IBinder asBinder() {
        return this.a;
    }
}
