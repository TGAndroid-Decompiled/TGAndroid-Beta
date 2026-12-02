package defpackage;

import android.os.IBinder;
import android.os.IInterface;
public abstract class azd extends pmd implements k4e {
    public static k4e asInterface(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.flags.IFlagProvider");
        if (queryLocalInterface instanceof k4e) {
            return (k4e) queryLocalInterface;
        }
        return new ssd(iBinder);
    }
}
