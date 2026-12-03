package defpackage;

import java.util.concurrent.Future;
public abstract class due {
    public static Object a(Future future) {
        Object obj;
        boolean z = false;
        if (future.isDone()) {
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
        knb.g(a6f.a("Future was expected to be done: %s", future));
        return null;
    }

    public static xr5 b(RuntimeException runtimeException) {
        ?? obj = new Object();
        obj.m(runtimeException);
        return obj;
    }

    public static yr5 c(Object obj) {
        if (obj == null) {
            return yr5.b;
        }
        return new yr5(obj);
    }
}
