package defpackage;

import android.os.IBinder;
import android.os.IInterface;
public final class mif implements IInterface {
    public final IBinder a;

    public mif(IBinder iBinder) {
        this.a = iBinder;
    }

    @Override
    public final IBinder asBinder() {
        return this.a;
    }
}
