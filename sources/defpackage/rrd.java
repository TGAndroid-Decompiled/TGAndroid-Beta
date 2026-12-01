package defpackage;

import android.os.IBinder;
import android.os.IInterface;
public final class rrd implements j3e, IInterface {
    public final IBinder a;

    public rrd(IBinder iBinder) {
        this.a = iBinder;
    }

    @Override
    public final IBinder asBinder() {
        return this.a;
    }
}
