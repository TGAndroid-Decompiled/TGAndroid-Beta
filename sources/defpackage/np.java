package defpackage;

import android.app.Activity;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import j$.util.Objects;
public abstract class np {
    public static OnBackInvokedDispatcher a(Activity activity) {
        return activity.getOnBackInvokedDispatcher();
    }

    public static OnBackInvokedCallback b(Object obj, tp tpVar) {
        Objects.requireNonNull(tpVar);
        mp mpVar = new mp(tpVar, (byte) 0);
        pg.a(obj).registerOnBackInvokedCallback(1000000, mpVar);
        return mpVar;
    }

    public static void c(Object obj, Object obj2) {
        pg.a(obj).unregisterOnBackInvokedCallback((OnBackInvokedCallback) obj2);
    }
}
