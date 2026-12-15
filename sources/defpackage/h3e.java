package defpackage;

import android.os.IBinder;
import android.os.IInterface;
public abstract class h3e extends xqd implements s8e {
    public static s8e asInterface(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.flags.IFlagProvider");
        if (queryLocalInterface instanceof s8e) {
            return (s8e) queryLocalInterface;
        }
        return new zwd(iBinder);
    }
}
