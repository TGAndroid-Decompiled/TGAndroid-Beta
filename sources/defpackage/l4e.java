package defpackage;

import android.os.IBinder;
import android.os.IInterface;
public final class l4e implements IInterface {
    public final IBinder a;

    public l4e(IBinder iBinder) {
        this.a = iBinder;
    }

    @Override
    public final IBinder asBinder() {
        return this.a;
    }
}
