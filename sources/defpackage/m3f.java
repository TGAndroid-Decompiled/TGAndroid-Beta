package defpackage;

import android.os.IBinder;
import android.os.IInterface;
public final class m3f implements IInterface {
    public final IBinder a;

    public m3f(IBinder iBinder) {
        this.a = iBinder;
    }

    @Override
    public final IBinder asBinder() {
        return this.a;
    }
}
