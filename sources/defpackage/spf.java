package defpackage;

import android.os.IBinder;
import android.os.IInterface;
public final class spf implements IInterface {
    public final IBinder a;

    public spf(IBinder iBinder) {
        this.a = iBinder;
    }

    @Override
    public final IBinder asBinder() {
        return this.a;
    }
}
