package defpackage;

import android.os.StrictMode;
import java.util.concurrent.Callable;
public abstract class tii {
    public static gci a;

    public static Object a(Callable callable) {
        StrictMode.ThreadPolicy threadPolicy = StrictMode.getThreadPolicy();
        try {
            StrictMode.setThreadPolicy(StrictMode.ThreadPolicy.LAX);
            return callable.call();
        } finally {
            StrictMode.setThreadPolicy(threadPolicy);
        }
    }

    public static synchronized hhi b(pgi pgiVar) {
        hhi hhiVar;
        synchronized (tii.class) {
            gci gciVar = a;
            if (gciVar == null) {
                gciVar = new gci((byte) 2);
                a = gciVar;
            }
            hhiVar = (hhi) gciVar.c(pgiVar);
        }
        return hhiVar;
    }

    public static synchronized hhi c() {
        hhi b;
        synchronized (tii.class) {
            b = b(new Object());
        }
        return b;
    }
}
