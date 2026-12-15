package defpackage;

import android.os.IBinder;
import android.os.IInterface;
public final class jgd implements ngd, IInterface {
    public final IBinder a;

    public jgd(IBinder iBinder) {
        this.a = iBinder;
    }

    @Override
    public final IBinder asBinder() {
        return this.a;
    }
}
