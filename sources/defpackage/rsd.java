package defpackage;

import android.os.IBinder;
import android.os.IInterface;
public final class rsd implements j4e, IInterface {
    public final IBinder a;

    public rsd(IBinder iBinder) {
        this.a = iBinder;
    }

    @Override
    public final IBinder asBinder() {
        return this.a;
    }
}
