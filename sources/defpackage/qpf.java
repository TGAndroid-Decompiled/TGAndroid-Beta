package defpackage;

import android.content.Context;
import java.lang.ref.WeakReference;
import org.telegram.ui.LaunchActivity;
public final class qpf {
    public static WeakReference b;
    public final jd4 a;

    public qpf(Context context) {
        this.a = new s35(context, l4e.a, ko.g, new lpf((byte) 19));
    }

    public static synchronized qpf a(LaunchActivity launchActivity) {
        qpf qpfVar;
        synchronized (qpf.class) {
            WeakReference weakReference = b;
            if (weakReference == null) {
                qpfVar = null;
            } else {
                qpfVar = (qpf) weakReference.get();
            }
            if (qpfVar == null) {
                qpfVar = new qpf(launchActivity.getApplicationContext());
                b = new WeakReference(qpfVar);
            }
        }
        return qpfVar;
    }
}
