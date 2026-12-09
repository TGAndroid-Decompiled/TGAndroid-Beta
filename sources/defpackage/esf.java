package defpackage;

import android.content.Context;
import java.lang.ref.WeakReference;
import org.telegram.ui.LaunchActivity;
public final class esf {
    public static WeakReference b;
    public final ae4 a;

    public esf(Context context) {
        this.a = new k55(context, z6e.a, wo.g, new zrf((byte) 19));
    }

    public static synchronized esf a(LaunchActivity launchActivity) {
        esf esfVar;
        synchronized (esf.class) {
            WeakReference weakReference = b;
            if (weakReference == null) {
                esfVar = null;
            } else {
                esfVar = (esf) weakReference.get();
            }
            if (esfVar == null) {
                esfVar = new esf(launchActivity.getApplicationContext());
                b = new WeakReference(esfVar);
            }
        }
        return esfVar;
    }
}
