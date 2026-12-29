package defpackage;

import android.os.IBinder;
import android.os.IInterface;
public final class hih implements IInterface {
    public final IBinder a;

    public hih(IBinder iBinder) {
        this.a = iBinder;
    }

    @Override
    public final IBinder asBinder() {
        return this.a;
    }
}
