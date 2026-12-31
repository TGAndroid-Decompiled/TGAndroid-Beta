package defpackage;

import android.os.Looper;
import java.util.Arrays;
import java.util.Iterator;
import java.util.ServiceConfigurationError;
public abstract class bn6 {
    public static final zh5 a;

    static {
        Object obj;
        int i = ekb.a;
        try {
            System.getProperty("kotlinx.coroutines.fast.service.loader");
        } catch (SecurityException unused) {
        }
        try {
            Iterator it = Arrays.asList(new Object()).iterator();
            it.getClass();
            Iterator it2 = dca.a(new wt2(new eca(it, (byte) 1))).iterator();
            if (!it2.hasNext()) {
                obj = null;
            } else {
                Object next = it2.next();
                if (it2.hasNext()) {
                    ((ll) next).getClass();
                    do {
                        ((ll) it2.next()).getClass();
                    } while (it2.hasNext());
                    obj = next;
                } else {
                    obj = next;
                }
            }
            if (((ll) obj) != null) {
                Looper mainLooper = Looper.getMainLooper();
                if (mainLooper != null) {
                    a = new zh5(ai5.a(mainLooper), false);
                    return;
                } else {
                    une.b("The main looper is not available");
                    return;
                }
            }
            une.b("Module with the Main dispatcher is missing. Add dependency providing the Main dispatcher, e.g. 'kotlinx-coroutines-android' and ensure it has the same version as 'kotlinx-coroutines-core'");
        } catch (Throwable th) {
            throw new ServiceConfigurationError(th.getMessage(), th);
        }
    }
}
