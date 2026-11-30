package defpackage;

import android.os.IBinder;
import android.os.IInterface;
public abstract class dvd extends tid implements o0e {
    public static o0e asInterface(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.flags.IFlagProvider");
        if (queryLocalInterface instanceof o0e) {
            return (o0e) queryLocalInterface;
        }
        return new wod(iBinder);
    }
}
