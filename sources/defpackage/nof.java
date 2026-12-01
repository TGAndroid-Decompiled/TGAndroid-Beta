package defpackage;

import android.content.Context;
import java.lang.ref.WeakReference;
import org.telegram.ui.LaunchActivity;
public final class nof {
    public static WeakReference b;
    public final nc4 a;

    public nof(Context context) {
        this.a = new w25(context, i3e.a, vn.g, new iof((byte) 19));
    }

    public static synchronized nof a(LaunchActivity launchActivity) {
        nof nofVar;
        synchronized (nof.class) {
            WeakReference weakReference = b;
            if (weakReference == null) {
                nofVar = null;
            } else {
                nofVar = (nof) weakReference.get();
            }
            if (nofVar == null) {
                nofVar = new nof(launchActivity.getApplicationContext());
                b = new WeakReference(nofVar);
            }
        }
        return nofVar;
    }
}
