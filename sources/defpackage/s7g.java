package defpackage;

import android.os.IBinder;
import android.os.IInterface;
public final class s7g implements IInterface {
    public final IBinder a;

    public s7g(IBinder iBinder) {
        this.a = iBinder;
    }

    @Override
    public final IBinder asBinder() {
        return this.a;
    }
}
