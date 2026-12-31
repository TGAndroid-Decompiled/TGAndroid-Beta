package defpackage;

import java.util.concurrent.Future;
public abstract class hyh {
    public static Object a(Future future) {
        Object obj;
        a7i.s(future.isDone(), "Future was expected to be done: %s", future);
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

    public static kr5 b(Exception exc) {
        ?? obj = new Object();
        obj.n(exc);
        return obj;
    }

    public static lr5 c(Object obj) {
        if (obj == null) {
            return lr5.b;
        }
        return new lr5(obj);
    }
}
