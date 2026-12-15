package defpackage;

import android.content.Context;
import java.lang.ref.WeakReference;
import org.telegram.ui.LaunchActivity;
public final class buf {
    public static WeakReference b;
    public final qe4 a;

    public buf(Context context) {
        this.a = new d65(context, w8e.a, xo.g, new wtf((byte) 19));
    }

    public static synchronized buf a(LaunchActivity launchActivity) {
        buf bufVar;
        synchronized (buf.class) {
            WeakReference weakReference = b;
            if (weakReference == null) {
                bufVar = null;
            } else {
                bufVar = (buf) weakReference.get();
            }
            if (bufVar == null) {
                bufVar = new buf(launchActivity.getApplicationContext());
                b = new WeakReference(bufVar);
            }
        }
        return bufVar;
    }
}
