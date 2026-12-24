package defpackage;

import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
public final class ivc {
    public final nm5 a = new nm5((byte) 27);
    public final LinkedHashMap b = new LinkedHashMap();
    public final LinkedHashSet c = new LinkedHashSet();
    public volatile boolean d;

    public static void a(AutoCloseable autoCloseable) {
        if (autoCloseable != null) {
            try {
                m0c.w(autoCloseable);
            } catch (Exception e) {
                cub.c(e);
            }
        }
    }
}
