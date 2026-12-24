package defpackage;

import android.os.IBinder;
import android.os.IInterface;
public final class ltd implements ptd, IInterface {
    public final IBinder a;

    public ltd(IBinder iBinder) {
        this.a = iBinder;
    }

    @Override
    public final IBinder asBinder() {
        return this.a;
    }
}
