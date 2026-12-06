package defpackage;

import android.content.Context;
import java.lang.ref.WeakReference;
import org.telegram.ui.LaunchActivity;
public final class lrf {
    public static WeakReference b;
    public final wd4 a;

    public lrf(Context context) {
        this.a = new g45(context, g6e.a, po.g, new grf((byte) 19));
    }

    public static synchronized lrf a(LaunchActivity launchActivity) {
        lrf lrfVar;
        synchronized (lrf.class) {
            WeakReference weakReference = b;
            if (weakReference == null) {
                lrfVar = null;
            } else {
                lrfVar = (lrf) weakReference.get();
            }
            if (lrfVar == null) {
                lrfVar = new lrf(launchActivity.getApplicationContext());
                b = new WeakReference(lrfVar);
            }
        }
        return lrfVar;
    }
}
