package defpackage;

import android.os.IBinder;
import android.os.IInterface;
public final class evd implements x6e, IInterface {
    public final IBinder a;

    public evd(IBinder iBinder) {
        this.a = iBinder;
    }

    @Override
    public final IBinder asBinder() {
        return this.a;
    }
}
