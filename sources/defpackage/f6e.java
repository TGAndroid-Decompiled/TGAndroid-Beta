package defpackage;

import android.os.IBinder;
import android.os.IInterface;
public final class f6e implements IInterface {
    public final IBinder a;

    public f6e(IBinder iBinder) {
        this.a = iBinder;
    }

    @Override
    public final IBinder asBinder() {
        return this.a;
    }
}
