package defpackage;

import android.os.IBinder;
import android.os.IInterface;
public final class ord implements g3e, IInterface {
    public final IBinder a;

    public ord(IBinder iBinder) {
        this.a = iBinder;
    }

    @Override
    public final IBinder asBinder() {
        return this.a;
    }
}
