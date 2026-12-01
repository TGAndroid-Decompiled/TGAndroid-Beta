package defpackage;

import java.util.concurrent.Future;
public abstract class ete {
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
        qmb.g(b5f.a("Future was expected to be done: %s", future));
        return null;
    }

    public static cr5 b(RuntimeException runtimeException) {
        ?? obj = new Object();
        obj.m(runtimeException);
        return obj;
    }

    public static dr5 c(Object obj) {
        if (obj == null) {
            return dr5.b;
        }
        return new dr5(obj);
    }
}
