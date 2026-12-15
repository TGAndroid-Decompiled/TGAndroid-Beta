package defpackage;

import android.os.IBinder;
import android.os.IInterface;
public final class pwd implements i8e, IInterface {
    public final IBinder a;

    public pwd(IBinder iBinder) {
        this.a = iBinder;
    }

    @Override
    public final IBinder asBinder() {
        return this.a;
    }
}
