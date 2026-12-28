package defpackage;

import android.app.Activity;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import j$.util.Objects;
public abstract class hq {
    public static OnBackInvokedDispatcher a(Activity activity) {
        return activity.getOnBackInvokedDispatcher();
    }

    public static OnBackInvokedCallback b(Object obj, nq nqVar) {
        Objects.requireNonNull(nqVar);
        gq gqVar = new gq(nqVar, (byte) 0);
        sh.a(obj).registerOnBackInvokedCallback(1000000, gqVar);
        return gqVar;
    }

    public static void c(Object obj, Object obj2) {
        sh.a(obj).unregisterOnBackInvokedCallback((OnBackInvokedCallback) obj2);
    }
}
