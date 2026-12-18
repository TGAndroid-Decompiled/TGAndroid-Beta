package defpackage;

import java.util.concurrent.Future;
public abstract class l9f {
    public static Object a(Future future) {
        Object obj;
        nif.s(future.isDone(), "Future was expected to be done: %s", future);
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

    public static iz5 b(Exception exc) {
        ?? obj = new Object();
        obj.m(exc);
        return obj;
    }

    public static jz5 c(Object obj) {
        if (obj == null) {
            return jz5.b;
        }
        return new jz5(obj);
    }
}
