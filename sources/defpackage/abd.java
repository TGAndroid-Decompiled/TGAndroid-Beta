package defpackage;

import android.os.IBinder;
import android.os.IInterface;
public final class abd implements ebd, IInterface {
    public final IBinder a;

    public abd(IBinder iBinder) {
        this.a = iBinder;
    }

    @Override
    public final IBinder asBinder() {
        return this.a;
    }
}
