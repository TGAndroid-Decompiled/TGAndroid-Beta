package defpackage;

import android.os.IBinder;
import android.os.IInterface;
public abstract class hge extends x3e implements sle {
    public static sle asInterface(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.flags.IFlagProvider");
        if (queryLocalInterface instanceof sle) {
            return (sle) queryLocalInterface;
        }
        return new z9e(iBinder);
    }
}
