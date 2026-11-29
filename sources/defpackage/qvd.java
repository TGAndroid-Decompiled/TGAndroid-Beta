package defpackage;

import android.os.IBinder;
import android.os.IInterface;
public abstract class qvd extends fjd implements b1e {
    public static b1e asInterface(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.flags.IFlagProvider");
        if (queryLocalInterface instanceof b1e) {
            return (b1e) queryLocalInterface;
        }
        return new ipd(iBinder);
    }
}
