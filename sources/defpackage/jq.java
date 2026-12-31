package defpackage;

import android.app.Activity;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import j$.util.Objects;
public abstract class jq {
    public static OnBackInvokedDispatcher a(Activity activity) {
        return activity.getOnBackInvokedDispatcher();
    }

    public static OnBackInvokedCallback b(Object obj, pq pqVar) {
        Objects.requireNonNull(pqVar);
        iq iqVar = new iq(pqVar, (byte) 0);
        uh.a(obj).registerOnBackInvokedCallback(1000000, iqVar);
        return iqVar;
    }

    public static void c(Object obj, Object obj2) {
        uh.a(obj).unregisterOnBackInvokedCallback((OnBackInvokedCallback) obj2);
    }
}
