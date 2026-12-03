package defpackage;

import android.os.IBinder;
import android.os.IInterface;
public final class k4e implements IInterface {
    public final IBinder a;

    public k4e(IBinder iBinder) {
        this.a = iBinder;
    }

    @Override
    public final IBinder asBinder() {
        return this.a;
    }
}
