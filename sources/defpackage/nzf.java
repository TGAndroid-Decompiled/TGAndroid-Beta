package defpackage;

import android.os.IBinder;
import android.os.IInterface;
public abstract class nzf extends enf implements y4g {
    public static y4g asInterface(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.flags.IFlagProvider");
        if (queryLocalInterface instanceof y4g) {
            return (y4g) queryLocalInterface;
        }
        return new gtf(iBinder);
    }
}
