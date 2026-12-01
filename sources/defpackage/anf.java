package defpackage;

import android.os.IBinder;
import android.os.IInterface;
public final class anf implements IInterface {
    public final IBinder a;

    public anf(IBinder iBinder) {
        this.a = iBinder;
    }

    @Override
    public final IBinder asBinder() {
        return this.a;
    }
}
