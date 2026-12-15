package defpackage;

import android.os.IBinder;
import android.os.IInterface;
public final class j8e implements IInterface {
    public final IBinder a;

    public j8e(IBinder iBinder) {
        this.a = iBinder;
    }

    @Override
    public final IBinder asBinder() {
        return this.a;
    }
}
