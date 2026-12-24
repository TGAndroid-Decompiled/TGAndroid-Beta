package defpackage;

import android.os.IBinder;
import android.os.IInterface;
public abstract class u6e extends jud implements ece {
    public static ece asInterface(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.flags.IFlagProvider");
        if (queryLocalInterface instanceof ece) {
            return (ece) queryLocalInterface;
        }
        return new o0e(iBinder);
    }
}
