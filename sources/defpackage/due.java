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
        jnb.g(a6f.a("Future was expected to be done: %s", future));
        return null;
    }

    public static vr5 b(RuntimeException runtimeException) {
        ?? obj = new Object();
        obj.m(runtimeException);
        return obj;
    }

    public static wr5 c(Object obj) {
        if (obj == null) {
            return wr5.b;
        }
        return new wr5(obj);
    }
}
