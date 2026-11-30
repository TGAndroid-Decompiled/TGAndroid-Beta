package defpackage;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
public abstract class iq6 extends Binder implements fl5 {
    public static fl5 a(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("androidx.media3.session.IMediaController");
        if (queryLocalInterface != null && (queryLocalInterface instanceof fl5)) {
            return (fl5) queryLocalInterface;
        }
        ?? obj = new Object();
        obj.a = iBinder;
        return obj;
    }
}
