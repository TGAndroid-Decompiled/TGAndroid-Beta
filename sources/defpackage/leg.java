package defpackage;

import android.os.IBinder;
import android.os.IInterface;
public final class leg implements peg, IInterface {
    public final IBinder a;

    public leg(IBinder iBinder) {
        this.a = iBinder;
    }

    @Override
    public final IBinder asBinder() {
        return this.a;
    }
}
