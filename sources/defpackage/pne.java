package defpackage;

import android.os.IBinder;
import android.os.IInterface;
public final class pne implements IInterface {
    public final IBinder a;

    public pne(IBinder iBinder) {
        this.a = iBinder;
    }

    @Override
    public final IBinder asBinder() {
        return this.a;
    }
}
