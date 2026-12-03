package defpackage;

import android.os.IBinder;
import android.os.IInterface;
public final class rgd implements IInterface {
    public final IBinder a;

    public rgd(IBinder iBinder) {
        this.a = iBinder;
    }

    @Override
    public final IBinder asBinder() {
        return this.a;
    }
}
