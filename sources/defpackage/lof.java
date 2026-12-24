package defpackage;

import android.os.IBinder;
import android.os.IInterface;
public final class lof implements IInterface {
    public final IBinder a;

    public lof(IBinder iBinder) {
        this.a = iBinder;
    }

    @Override
    public final IBinder asBinder() {
        return this.a;
    }
}
