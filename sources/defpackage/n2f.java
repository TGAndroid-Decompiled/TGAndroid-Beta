package defpackage;

import android.os.IBinder;
import android.os.IInterface;
public final class n2f implements IInterface {
    public final IBinder a;

    public n2f(IBinder iBinder) {
        this.a = iBinder;
    }

    @Override
    public final IBinder asBinder() {
        return this.a;
    }
}
