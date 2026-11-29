package defpackage;

import android.content.Context;
import java.lang.ref.WeakReference;
import org.telegram.ui.LaunchActivity;
public final class imf {
    public static WeakReference b;
    public final tb4 a;

    public imf(Context context) {
        this.a = new z15(context, d1e.a, xo.g, new dmf((byte) 19));
    }

    public static synchronized imf a(LaunchActivity launchActivity) {
        imf imfVar;
        synchronized (imf.class) {
            WeakReference weakReference = b;
            if (weakReference == null) {
                imfVar = null;
            } else {
                imfVar = (imf) weakReference.get();
            }
            if (imfVar == null) {
                imfVar = new imf(launchActivity.getApplicationContext());
                b = new WeakReference(imfVar);
            }
        }
        return imfVar;
    }
}
