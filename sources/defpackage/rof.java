package defpackage;

import android.content.Context;
import java.lang.ref.WeakReference;
import org.telegram.ui.LaunchActivity;
public final class rof {
    public static WeakReference b;
    public final nc4 a;

    public rof(Context context) {
        this.a = new w25(context, m3e.a, vn.g, new mof((byte) 19));
    }

    public static synchronized rof a(LaunchActivity launchActivity) {
        rof rofVar;
        synchronized (rof.class) {
            WeakReference weakReference = b;
            if (weakReference == null) {
                rofVar = null;
            } else {
                rofVar = (rof) weakReference.get();
            }
            if (rofVar == null) {
                rofVar = new rof(launchActivity.getApplicationContext());
                b = new WeakReference(rofVar);
            }
        }
        return rofVar;
    }
}
