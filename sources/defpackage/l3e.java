package defpackage;

import android.os.IBinder;
import android.os.IInterface;
public abstract class l3e extends brd implements w8e {
    public static w8e asInterface(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.flags.IFlagProvider");
        if (queryLocalInterface instanceof w8e) {
            return (w8e) queryLocalInterface;
        }
        return new dxd(iBinder);
    }
}
