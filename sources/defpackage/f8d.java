package defpackage;

import android.os.IBinder;
import android.os.IInterface;
public final class f8d implements j8d, IInterface {
    public final IBinder a;

    public f8d(IBinder iBinder) {
        this.a = iBinder;
    }

    @Override
    public final IBinder asBinder() {
        return this.a;
    }
}
