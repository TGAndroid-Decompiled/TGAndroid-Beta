package defpackage;

import android.content.Context;
import java.lang.ref.WeakReference;
import org.telegram.ui.LaunchActivity;
public final class m5g {
    public static WeakReference b;
    public final fj4 a;

    public m5g(Context context) {
        this.a = new yb5(context, lke.a, yp.g, new twf((byte) 20));
    }

    public static synchronized m5g a(LaunchActivity launchActivity) {
        m5g m5gVar;
        synchronized (m5g.class) {
            WeakReference weakReference = b;
            if (weakReference == null) {
                m5gVar = null;
            } else {
                m5gVar = (m5g) weakReference.get();
            }
            if (m5gVar == null) {
                m5gVar = new m5g(launchActivity.getApplicationContext());
                b = new WeakReference(m5gVar);
            }
        }
        return m5gVar;
    }
}
