package defpackage;

import android.os.IBinder;
import android.os.IInterface;
public abstract class t0e extends jod implements e6e {
    public static e6e asInterface(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.flags.IFlagProvider");
        if (queryLocalInterface instanceof e6e) {
            return (e6e) queryLocalInterface;
        }
        return new mud(iBinder);
    }
}
