package defpackage;

import android.content.Context;
import java.lang.ref.WeakReference;
import org.telegram.ui.LaunchActivity;
public final class rpf {
    public static WeakReference b;
    public final jd4 a;

    public rpf(Context context) {
        this.a = new r35(context, m4e.a, jo.g, new mpf((byte) 19));
    }

    public static synchronized rpf a(LaunchActivity launchActivity) {
        rpf rpfVar;
        synchronized (rpf.class) {
            WeakReference weakReference = b;
            if (weakReference == null) {
                rpfVar = null;
            } else {
                rpfVar = (rpf) weakReference.get();
            }
            if (rpfVar == null) {
                rpfVar = new rpf(launchActivity.getApplicationContext());
                b = new WeakReference(rpfVar);
            }
        }
        return rpfVar;
    }
}
