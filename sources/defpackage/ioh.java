package defpackage;

import android.os.IBinder;
import android.os.IInterface;
public final class ioh implements IInterface {
    public final IBinder a;
    public final String b;

    public ioh(IBinder iBinder, String str) {
        this.a = iBinder;
        this.b = str;
    }

    @Override
    public final IBinder asBinder() {
        return this.a;
    }
}
