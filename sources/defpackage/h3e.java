package defpackage;

import android.os.IBinder;
import android.os.IInterface;
public final class h3e implements IInterface {
    public final IBinder a;

    public h3e(IBinder iBinder) {
        this.a = iBinder;
    }

    @Override
    public final IBinder asBinder() {
        return this.a;
    }
}
