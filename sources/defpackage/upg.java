package defpackage;

import android.os.IBinder;
import android.os.IInterface;
public abstract class upg extends mdg implements fvg {
    public static fvg asInterface(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.flags.IFlagProvider");
        if (queryLocalInterface instanceof fvg) {
            return (fvg) queryLocalInterface;
        }
        return new ojg(iBinder);
    }
}
