package defpackage;

import android.os.SystemClock;
import java.util.LinkedHashMap;
public abstract class re3 {
    public static final LinkedHashMap a = new LinkedHashMap();

    static {
        SystemClock.elapsedRealtime();
    }

    public static synchronized void a(boolean z, boolean z2) {
        synchronized (re3.class) {
            b();
        }
    }

    public static synchronized void b() {
        synchronized (re3.class) {
        }
    }

    public static synchronized void c() {
        synchronized (re3.class) {
            b();
        }
    }

    public static synchronized void d() {
        synchronized (re3.class) {
            a.clear();
            SystemClock.elapsedRealtime();
        }
    }
}
