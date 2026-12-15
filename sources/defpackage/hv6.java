package defpackage;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
public abstract class hv6 extends Binder implements nq5 {
    public static nq5 a(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("androidx.media3.session.IMediaController");
        if (queryLocalInterface != null && (queryLocalInterface instanceof nq5)) {
            return (nq5) queryLocalInterface;
        }
        ?? obj = new Object();
        obj.a = iBinder;
        return obj;
    }
}
