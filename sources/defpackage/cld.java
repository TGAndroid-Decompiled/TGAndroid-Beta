package defpackage;

import android.os.IBinder;
import android.os.IInterface;
public final class cld implements IInterface {
    public final IBinder a;

    public cld(IBinder iBinder) {
        this.a = iBinder;
    }

    @Override
    public final IBinder asBinder() {
        return this.a;
    }
}
