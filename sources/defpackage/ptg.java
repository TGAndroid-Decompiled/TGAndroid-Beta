package defpackage;

import android.os.IBinder;
import android.os.IInterface;
public abstract class ptg extends ghg implements azg {
    public static azg asInterface(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.flags.IFlagProvider");
        if (queryLocalInterface instanceof azg) {
            return (azg) queryLocalInterface;
        }
        return new ing(iBinder);
    }
}
