package defpackage;

import android.content.Context;
import java.lang.ref.WeakReference;
import org.telegram.ui.LaunchActivity;
public final class duf {
    public static WeakReference b;
    public final qe4 a;

    public duf(Context context) {
        this.a = new f65(context, y8e.a, xo.g, new ytf((byte) 19));
    }

    public static synchronized duf a(LaunchActivity launchActivity) {
        duf dufVar;
        synchronized (duf.class) {
            WeakReference weakReference = b;
            if (weakReference == null) {
                dufVar = null;
            } else {
                dufVar = (duf) weakReference.get();
            }
            if (dufVar == null) {
                dufVar = new duf(launchActivity.getApplicationContext());
                b = new WeakReference(dufVar);
            }
        }
        return dufVar;
    }
}
