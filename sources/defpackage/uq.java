package defpackage;

import android.app.Activity;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import j$.util.Objects;
public abstract class uq {
    public static OnBackInvokedDispatcher a(Activity activity) {
        return activity.getOnBackInvokedDispatcher();
    }

    public static OnBackInvokedCallback b(Object obj, ar arVar) {
        Objects.requireNonNull(arVar);
        tq tqVar = new tq(arVar, (byte) 0);
        vh.a(obj).registerOnBackInvokedCallback(1000000, tqVar);
        return tqVar;
    }

    public static void c(Object obj, Object obj2) {
        vh.a(obj).unregisterOnBackInvokedCallback((OnBackInvokedCallback) obj2);
    }
}
