package defpackage;

import android.content.Context;
import java.lang.ref.WeakReference;
import org.telegram.ui.LaunchActivity;
public final class onf {
    public static WeakReference b;
    public final sb4 a;

    public onf(Context context) {
        this.a = new y15(context, j2e.a, wn.g, new jnf((byte) 19));
    }

    public static synchronized onf a(LaunchActivity launchActivity) {
        onf onfVar;
        synchronized (onf.class) {
            WeakReference weakReference = b;
            if (weakReference == null) {
                onfVar = null;
            } else {
                onfVar = (onf) weakReference.get();
            }
            if (onfVar == null) {
                onfVar = new onf(launchActivity.getApplicationContext());
                b = new WeakReference(onfVar);
            }
        }
        return onfVar;
    }
}
