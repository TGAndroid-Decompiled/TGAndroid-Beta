package defpackage;

import android.os.IBinder;
import android.os.IInterface;
public final class l3e implements IInterface {
    public final IBinder a;

    public l3e(IBinder iBinder) {
        this.a = iBinder;
    }

    @Override
    public final IBinder asBinder() {
        return this.a;
    }
}
