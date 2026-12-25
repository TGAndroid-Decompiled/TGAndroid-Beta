package defpackage;

import java.util.concurrent.Future;
public abstract class vaf {
    public static Object a(Future future) {
        Object obj;
        tjf.s(future.isDone(), "Future was expected to be done: %s", future);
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

    public static l06 b(Exception exc) {
        ?? obj = new Object();
        obj.m(exc);
        return obj;
    }

    public static m06 c(Object obj) {
        if (obj == null) {
            return m06.b;
        }
        return new m06(obj);
    }
}
