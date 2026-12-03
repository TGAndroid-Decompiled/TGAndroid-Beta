package defpackage;

import android.app.Activity;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import j$.util.Objects;
public abstract class ip {
    public static OnBackInvokedDispatcher a(Activity activity) {
        return activity.getOnBackInvokedDispatcher();
    }

    public static OnBackInvokedCallback b(Object obj, op opVar) {
        Objects.requireNonNull(opVar);
        hp hpVar = new hp(opVar, (byte) 0);
        jg.a(obj).registerOnBackInvokedCallback(1000000, hpVar);
        return hpVar;
    }

    public static void c(Object obj, Object obj2) {
        jg.a(obj).unregisterOnBackInvokedCallback((OnBackInvokedCallback) obj2);
    }
}
