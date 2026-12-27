package defpackage;

import android.content.Context;
import java.lang.ref.WeakReference;
import org.telegram.ui.LaunchActivity;
public final class bqh {
    public static WeakReference b;
    public final aj4 a;

    public bqh(Context context) {
        this.a = new vb5(context, a5g.a, wp.g, new ihh((byte) 20));
    }

    public static synchronized bqh a(LaunchActivity launchActivity) {
        bqh bqhVar;
        synchronized (bqh.class) {
            WeakReference weakReference = b;
            if (weakReference == null) {
                bqhVar = null;
            } else {
                bqhVar = (bqh) weakReference.get();
            }
            if (bqhVar == null) {
                bqhVar = new bqh(launchActivity.getApplicationContext());
                b = new WeakReference(bqhVar);
            }
        }
        return bqhVar;
    }
}
