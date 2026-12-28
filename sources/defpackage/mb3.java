package defpackage;

import android.os.SystemClock;
import java.util.LinkedHashMap;
public abstract class mb3 {
    public static final LinkedHashMap a = new LinkedHashMap();

    static {
        SystemClock.elapsedRealtime();
    }

    public static synchronized void a(boolean z, boolean z2) {
        synchronized (mb3.class) {
            b();
        }
    }

    public static synchronized void b() {
        synchronized (mb3.class) {
        }
    }

    public static synchronized void c() {
        synchronized (mb3.class) {
            b();
        }
    }

    public static synchronized void d() {
        synchronized (mb3.class) {
            a.clear();
            SystemClock.elapsedRealtime();
        }
    }
}
