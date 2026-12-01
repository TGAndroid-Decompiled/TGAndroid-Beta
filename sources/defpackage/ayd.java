package defpackage;

import android.os.IBinder;
import android.os.IInterface;
public abstract class ayd extends pld implements k3e {
    public static k3e asInterface(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.flags.IFlagProvider");
        if (queryLocalInterface instanceof k3e) {
            return (k3e) queryLocalInterface;
        }
        return new srd(iBinder);
    }
}
