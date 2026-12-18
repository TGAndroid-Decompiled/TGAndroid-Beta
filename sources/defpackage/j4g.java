package defpackage;

import android.content.Context;
import java.lang.ref.WeakReference;
import org.telegram.ui.LaunchActivity;
public final class j4g {
    public static WeakReference b;
    public final di4 a;

    public j4g(Context context) {
        this.a = new ta5(context, eje.a, yo.g, new pvf((byte) 20));
    }

    public static synchronized j4g a(LaunchActivity launchActivity) {
        j4g j4gVar;
        synchronized (j4g.class) {
            WeakReference weakReference = b;
            if (weakReference == null) {
                j4gVar = null;
            } else {
                j4gVar = (j4g) weakReference.get();
            }
            if (j4gVar == null) {
                j4gVar = new j4g(launchActivity.getApplicationContext());
                b = new WeakReference(j4gVar);
            }
        }
        return j4gVar;
    }
}
