package defpackage;

import java.util.concurrent.ThreadPoolExecutor;
public final class tz3 extends bte {
    public final bte a;
    public final ThreadPoolExecutor b;

    public tz3(bte bteVar, ThreadPoolExecutor threadPoolExecutor) {
        this.a = bteVar;
        this.b = threadPoolExecutor;
    }

    @Override
    public final void a(Throwable th) {
        ThreadPoolExecutor threadPoolExecutor = this.b;
        try {
            this.a.a(th);
        } finally {
            threadPoolExecutor.shutdown();
        }
    }

    @Override
    public final void b(k7d k7dVar) {
        ThreadPoolExecutor threadPoolExecutor = this.b;
        try {
            this.a.b(k7dVar);
        } finally {
            threadPoolExecutor.shutdown();
        }
    }
}
