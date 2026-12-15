package defpackage;

import android.os.IBinder;
import android.os.IInterface;
public final class lgd implements pgd, IInterface {
    public final IBinder a;

    public lgd(IBinder iBinder) {
        this.a = iBinder;
    }

    @Override
    public final IBinder asBinder() {
        return this.a;
    }
}
