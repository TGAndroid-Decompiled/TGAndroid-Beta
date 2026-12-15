package defpackage;

import android.os.IBinder;
import android.os.IInterface;
public final class isf implements IInterface {
    public final IBinder a;
    public final String b;

    public isf(IBinder iBinder, String str) {
        this.a = iBinder;
        this.b = str;
    }

    @Override
    public final IBinder asBinder() {
        return this.a;
    }
}
