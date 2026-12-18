package defpackage;

import android.os.IBinder;
import android.os.IInterface;
public final class rvd implements IInterface {
    public final IBinder a;

    public rvd(IBinder iBinder) {
        this.a = iBinder;
    }

    @Override
    public final IBinder asBinder() {
        return this.a;
    }
}
