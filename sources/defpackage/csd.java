package defpackage;

import android.os.IBinder;
import android.os.IInterface;
public final class csd implements gsd, IInterface {
    public final IBinder a;

    public csd(IBinder iBinder) {
        this.a = iBinder;
    }

    @Override
    public final IBinder asBinder() {
        return this.a;
    }
}
