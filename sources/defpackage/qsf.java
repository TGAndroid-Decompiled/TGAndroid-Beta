package defpackage;

import android.os.IBinder;
import android.os.IInterface;
public final class qsf implements IInterface {
    public final IBinder a;

    public qsf(IBinder iBinder) {
        this.a = iBinder;
    }

    @Override
    public final IBinder asBinder() {
        return this.a;
    }
}
