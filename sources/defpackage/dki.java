package defpackage;

import android.content.Context;
import java.lang.ref.WeakReference;
import org.telegram.ui.LaunchActivity;
public final class dki {
    public static WeakReference b;
    public final if4 a;

    public dki(Context context) {
        this.a = new u75(context, czg.a, jp.g, new ll2((byte) 21));
    }

    public static synchronized dki a(LaunchActivity launchActivity) {
        dki dkiVar;
        synchronized (dki.class) {
            WeakReference weakReference = b;
            if (weakReference == null) {
                dkiVar = null;
            } else {
                dkiVar = (dki) weakReference.get();
            }
            if (dkiVar == null) {
                dkiVar = new dki(launchActivity.getApplicationContext());
                b = new WeakReference(dkiVar);
            }
        }
        return dkiVar;
    }
}
