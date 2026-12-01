package defpackage;

import android.content.Context;
import java.lang.ref.WeakReference;
import org.telegram.ui.LaunchActivity;
public final class qof {
    public static WeakReference b;
    public final oc4 a;

    public qof(Context context) {
        this.a = new x25(context, l3e.a, vn.g, new lof((byte) 19));
    }

    public static synchronized qof a(LaunchActivity launchActivity) {
        qof qofVar;
        synchronized (qof.class) {
            WeakReference weakReference = b;
            if (weakReference == null) {
                qofVar = null;
            } else {
                qofVar = (qof) weakReference.get();
            }
            if (qofVar == null) {
                qofVar = new qof(launchActivity.getApplicationContext());
                b = new WeakReference(qofVar);
            }
        }
        return qofVar;
    }
}
