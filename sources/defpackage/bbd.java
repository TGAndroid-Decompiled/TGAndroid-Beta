package defpackage;

import android.os.IBinder;
import android.os.IInterface;
public final class bbd implements fbd, IInterface {
    public final IBinder a;

    public bbd(IBinder iBinder) {
        this.a = iBinder;
    }

    @Override
    public final IBinder asBinder() {
        return this.a;
    }
}
