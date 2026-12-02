package defpackage;

import android.os.IBinder;
import android.os.IInterface;
public final class acd implements ecd, IInterface {
    public final IBinder a;

    public acd(IBinder iBinder) {
        this.a = iBinder;
    }

    @Override
    public final IBinder asBinder() {
        return this.a;
    }
}
