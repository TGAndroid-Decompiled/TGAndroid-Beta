package defpackage;

import android.app.Activity;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import j$.util.Objects;
public abstract class up {
    public static OnBackInvokedDispatcher a(Activity activity) {
        return activity.getOnBackInvokedDispatcher();
    }

    public static OnBackInvokedCallback b(Object obj, aq aqVar) {
        Objects.requireNonNull(aqVar);
        tp tpVar = new tp(aqVar, (byte) 0);
        ug.a(obj).registerOnBackInvokedCallback(1000000, tpVar);
        return tpVar;
    }

    public static void c(Object obj, Object obj2) {
        ug.a(obj).unregisterOnBackInvokedCallback((OnBackInvokedCallback) obj2);
    }
}
