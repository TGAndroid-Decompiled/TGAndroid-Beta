package defpackage;

import android.os.IBinder;
import android.os.IInterface;
public final class r8d implements v8d, IInterface {
    public final IBinder a;

    public r8d(IBinder iBinder) {
        this.a = iBinder;
    }

    @Override
    public final IBinder asBinder() {
        return this.a;
    }
}
