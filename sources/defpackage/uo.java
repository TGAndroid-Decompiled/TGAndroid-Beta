package defpackage;

import android.app.Activity;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import j$.util.Objects;
public abstract class uo {
    public static OnBackInvokedDispatcher a(Activity activity) {
        return activity.getOnBackInvokedDispatcher();
    }

    public static OnBackInvokedCallback b(Object obj, ap apVar) {
        Objects.requireNonNull(apVar);
        to toVar = new to(apVar, (byte) 0);
        ag.a(obj).registerOnBackInvokedCallback(1000000, toVar);
        return toVar;
    }

    public static void c(Object obj, Object obj2) {
        ag.a(obj).unregisterOnBackInvokedCallback((OnBackInvokedCallback) obj2);
    }
}
