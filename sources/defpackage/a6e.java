package defpackage;

import android.os.IBinder;
import android.os.IInterface;
public final class a6e implements IInterface {
    public final IBinder a;

    public a6e(IBinder iBinder) {
        this.a = iBinder;
    }

    @Override
    public final IBinder asBinder() {
        return this.a;
    }
}
