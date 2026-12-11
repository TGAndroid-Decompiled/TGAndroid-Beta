package defpackage;

import android.os.IBinder;
import android.os.IInterface;
public final class r6e implements IInterface {
    public final IBinder a;

    public r6e(IBinder iBinder) {
        this.a = iBinder;
    }

    @Override
    public final IBinder asBinder() {
        return this.a;
    }
}
