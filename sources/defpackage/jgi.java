package defpackage;

import android.content.Context;
import java.lang.ref.WeakReference;
import org.telegram.ui.LaunchActivity;
public final class jgi {
    public static WeakReference b;
    public final hf4 a;

    public jgi(Context context) {
        this.a = new t75(context, hvg.a, jp.g, new kl2((byte) 21));
    }

    public static synchronized jgi a(LaunchActivity launchActivity) {
        jgi jgiVar;
        synchronized (jgi.class) {
            WeakReference weakReference = b;
            if (weakReference == null) {
                jgiVar = null;
            } else {
                jgiVar = (jgi) weakReference.get();
            }
            if (jgiVar == null) {
                jgiVar = new jgi(launchActivity.getApplicationContext());
                b = new WeakReference(jgiVar);
            }
        }
        return jgiVar;
    }
}
