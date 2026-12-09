package defpackage;

import android.os.IBinder;
import android.os.IInterface;
public abstract class m1e extends cpd implements x6e {
    public static x6e asInterface(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.flags.IFlagProvider");
        if (queryLocalInterface instanceof x6e) {
            return (x6e) queryLocalInterface;
        }
        return new evd(iBinder);
    }
}
