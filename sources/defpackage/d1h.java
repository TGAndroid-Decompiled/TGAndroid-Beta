package defpackage;

import android.os.IBinder;
import android.os.IInterface;
public abstract class d1h extends vog implements o6h {
    public static o6h asInterface(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.flags.IFlagProvider");
        if (queryLocalInterface instanceof o6h) {
            return (o6h) queryLocalInterface;
        }
        return new xug(iBinder);
    }
}
