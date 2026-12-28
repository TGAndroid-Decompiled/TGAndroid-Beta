package defpackage;

import android.os.IBinder;
import android.os.IInterface;
public final class ojg implements fvg, IInterface {
    public final IBinder a;

    public ojg(IBinder iBinder) {
        this.a = iBinder;
    }

    @Override
    public final IBinder asBinder() {
        return this.a;
    }
}
