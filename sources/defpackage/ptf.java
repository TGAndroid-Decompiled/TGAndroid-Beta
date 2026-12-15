package defpackage;

import android.content.Context;
import java.lang.ref.WeakReference;
import org.telegram.ui.LaunchActivity;
public final class ptf {
    public static WeakReference b;
    public final ne4 a;

    public ptf(Context context) {
        this.a = new a65(context, k8e.a, xo.g, new ktf((byte) 19));
    }

    public static synchronized ptf a(LaunchActivity launchActivity) {
        ptf ptfVar;
        synchronized (ptf.class) {
            WeakReference weakReference = b;
            if (weakReference == null) {
                ptfVar = null;
            } else {
                ptfVar = (ptf) weakReference.get();
            }
            if (ptfVar == null) {
                ptfVar = new ptf(launchActivity.getApplicationContext());
                b = new WeakReference(ptfVar);
            }
        }
        return ptfVar;
    }
}
