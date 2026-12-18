package defpackage;

import android.os.IBinder;
import android.os.IInterface;
public abstract class qde extends j1e implements cje {
    public static cje asInterface(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.flags.IFlagProvider");
        if (queryLocalInterface instanceof cje) {
            return (cje) queryLocalInterface;
        }
        return new k7e(iBinder);
    }
}
