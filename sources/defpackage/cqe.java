package defpackage;

import java.util.concurrent.Future;
public abstract class cqe {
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
        wtb.i(d2f.a("Future was expected to be done: %s", future));
        return null;
    }

    public static bp5 b(RuntimeException runtimeException) {
        ?? obj = new Object();
        obj.m(runtimeException);
        return obj;
    }

    public static cp5 c(Object obj) {
        if (obj == null) {
            return cp5.b;
        }
        return new cp5(obj);
    }
}
