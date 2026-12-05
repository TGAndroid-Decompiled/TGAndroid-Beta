package defpackage;

import android.os.IBinder;
import android.os.IInterface;
public final class dpe implements IInterface {
    public final IBinder a;

    public dpe(IBinder iBinder) {
        this.a = iBinder;
    }

    @Override
    public final IBinder asBinder() {
        return this.a;
    }
}
