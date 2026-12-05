package defpackage;

import android.os.IBinder;
import android.os.IInterface;
public abstract class p0e extends eod implements z5e {
    public static z5e asInterface(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.flags.IFlagProvider");
        if (queryLocalInterface instanceof z5e) {
            return (z5e) queryLocalInterface;
        }
        return new hud(iBinder);
    }
}
