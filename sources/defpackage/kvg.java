package defpackage;

import java.util.concurrent.Future;
public abstract class kvg {
    public static Object a(Future future) {
        Object obj;
        i4h.s(future.isDone(), "Future was expected to be done: %s", future);
        boolean z = false;
        while (true) {
            try {
                obj = future.get();
                break;
            } catch (InterruptedException unused) {
                z = true;
            } catch (Throwable th) {
                if (z) {
                    Thread.currentThread().interrupt();
                }
                throw th;
            }
        }
        if (z) {
            Thread.currentThread().interrupt();
        }
        return obj;
    }

    public static h06 b(Exception exc) {
        ?? obj = new Object();
        obj.m(exc);
        return obj;
    }

    public static i06 c(Object obj) {
        if (obj == null) {
            return i06.b;
        }
        return new i06(obj);
    }
}
