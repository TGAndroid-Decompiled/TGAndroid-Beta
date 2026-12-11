package defpackage;

import android.os.IBinder;
import android.os.IInterface;
public abstract class f1e extends vod implements q6e {
    public static q6e asInterface(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.flags.IFlagProvider");
        if (queryLocalInterface instanceof q6e) {
            return (q6e) queryLocalInterface;
        }
        return new yud(iBinder);
    }
}
