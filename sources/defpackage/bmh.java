package defpackage;

import java.util.concurrent.Future;
public abstract class bmh {
    public static Object a(Future future) {
        Object obj;
        evh.s(future.isDone(), "Future was expected to be done: %s", future);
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

    public static ru5 b(Exception exc) {
        ?? obj = new Object();
        obj.m(exc);
        return obj;
    }

    public static su5 c(Object obj) {
        if (obj == null) {
            return su5.b;
        }
        return new su5(obj);
    }
}
