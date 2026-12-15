package defpackage;

import android.os.IBinder;
import android.os.IInterface;
public final class blf implements IInterface {
    public final IBinder a;

    public blf(IBinder iBinder) {
        this.a = iBinder;
    }

    @Override
    public final IBinder asBinder() {
        return this.a;
    }
}
