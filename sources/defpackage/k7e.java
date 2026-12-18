package defpackage;

import android.os.IBinder;
import android.os.IInterface;
public final class k7e implements cje, IInterface {
    public final IBinder a;

    public k7e(IBinder iBinder) {
        this.a = iBinder;
    }

    @Override
    public final IBinder asBinder() {
        return this.a;
    }
}
