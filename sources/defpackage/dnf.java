package defpackage;

import android.os.IBinder;
import android.os.IInterface;
public final class dnf implements IInterface {
    public final IBinder a;

    public dnf(IBinder iBinder) {
        this.a = iBinder;
    }

    @Override
    public final IBinder asBinder() {
        return this.a;
    }
}
