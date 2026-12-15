package defpackage;

import android.os.IBinder;
import android.os.IInterface;
public abstract class j3e extends zqd implements u8e {
    public static u8e asInterface(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.flags.IFlagProvider");
        if (queryLocalInterface instanceof u8e) {
            return (u8e) queryLocalInterface;
        }
        return new bxd(iBinder);
    }
}
