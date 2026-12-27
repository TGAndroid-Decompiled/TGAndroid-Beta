package defpackage;

import android.os.IBinder;
import android.os.IInterface;
public final class gtf implements y4g, IInterface {
    public final IBinder a;

    public gtf(IBinder iBinder) {
        this.a = iBinder;
    }

    @Override
    public final IBinder asBinder() {
        return this.a;
    }
}
