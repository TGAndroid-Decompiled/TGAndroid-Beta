package defpackage;

import android.os.IBinder;
import android.os.IInterface;
public final class ing implements azg, IInterface {
    public final IBinder a;

    public ing(IBinder iBinder) {
        this.a = iBinder;
    }

    @Override
    public final IBinder asBinder() {
        return this.a;
    }
}
