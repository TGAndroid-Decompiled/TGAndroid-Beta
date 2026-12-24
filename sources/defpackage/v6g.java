package defpackage;

import android.content.Context;
import java.lang.ref.WeakReference;
import org.telegram.ui.LaunchActivity;
public final class v6g {
    public static WeakReference b;
    public final hj4 a;

    public v6g(Context context) {
        this.a = new bc5(context, ule.a, yp.g, new cyf((byte) 20));
    }

    public static synchronized v6g a(LaunchActivity launchActivity) {
        v6g v6gVar;
        synchronized (v6g.class) {
            WeakReference weakReference = b;
            if (weakReference == null) {
                v6gVar = null;
            } else {
                v6gVar = (v6g) weakReference.get();
            }
            if (v6gVar == null) {
                v6gVar = new v6g(launchActivity.getApplicationContext());
                b = new WeakReference(v6gVar);
            }
        }
        return v6gVar;
    }
}
