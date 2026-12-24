package defpackage;

import android.content.Context;
import java.lang.ref.WeakReference;
import org.telegram.ui.LaunchActivity;
public final class lxf {
    public static WeakReference b;
    public final ne4 a;

    public lxf(Context context) {
        this.a = new n65(context, gce.a, xo.g, new gxf((byte) 19));
    }

    public static synchronized lxf a(LaunchActivity launchActivity) {
        lxf lxfVar;
        synchronized (lxf.class) {
            WeakReference weakReference = b;
            if (weakReference == null) {
                lxfVar = null;
            } else {
                lxfVar = (lxf) weakReference.get();
            }
            if (lxfVar == null) {
                lxfVar = new lxf(launchActivity.getApplicationContext());
                b = new WeakReference(lxfVar);
            }
        }
        return lxfVar;
    }
}
