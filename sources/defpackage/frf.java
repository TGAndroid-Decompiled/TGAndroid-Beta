package defpackage;

import android.content.Context;
import java.lang.ref.WeakReference;
import org.telegram.ui.LaunchActivity;
public final class frf {
    public static WeakReference b;
    public final sd4 a;

    public frf(Context context) {
        this.a = new a45(context, b6e.a, ko.g, new arf((byte) 19));
    }

    public static synchronized frf a(LaunchActivity launchActivity) {
        frf frfVar;
        synchronized (frf.class) {
            WeakReference weakReference = b;
            if (weakReference == null) {
                frfVar = null;
            } else {
                frfVar = (frf) weakReference.get();
            }
            if (frfVar == null) {
                frfVar = new frf(launchActivity.getApplicationContext());
                b = new WeakReference(frfVar);
            }
        }
        return frfVar;
    }
}
