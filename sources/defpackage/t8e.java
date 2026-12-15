package defpackage;

import android.os.IBinder;
import android.os.IInterface;
public final class t8e implements IInterface {
    public final IBinder a;

    public t8e(IBinder iBinder) {
        this.a = iBinder;
    }

    @Override
    public final IBinder asBinder() {
        return this.a;
    }
}
