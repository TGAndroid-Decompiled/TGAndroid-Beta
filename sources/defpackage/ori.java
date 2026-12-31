package defpackage;

import android.content.Context;
import java.lang.ref.WeakReference;
import org.telegram.ui.LaunchActivity;
public final class ori {
    public static WeakReference b;
    public final fd4 a;

    public ori(Context context) {
        this.a = new z45(context, q6h.a, lp.g, new yj2((byte) 21));
    }

    public static synchronized ori a(LaunchActivity launchActivity) {
        ori oriVar;
        synchronized (ori.class) {
            WeakReference weakReference = b;
            if (weakReference == null) {
                oriVar = null;
            } else {
                oriVar = (ori) weakReference.get();
            }
            if (oriVar == null) {
                oriVar = new ori(launchActivity.getApplicationContext());
                b = new WeakReference(oriVar);
            }
        }
        return oriVar;
    }
}
