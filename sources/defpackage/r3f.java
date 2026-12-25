package defpackage;

import android.os.IBinder;
import android.os.IInterface;
public final class r3f implements IInterface {
    public final IBinder a;

    public r3f(IBinder iBinder) {
        this.a = iBinder;
    }

    @Override
    public final IBinder asBinder() {
        return this.a;
    }
}
