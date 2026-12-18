package defpackage;

import java.util.concurrent.ThreadPoolExecutor;
public final class e34 extends a6f {
    public final a6f a;
    public final ThreadPoolExecutor b;

    public e34(a6f a6fVar, ThreadPoolExecutor threadPoolExecutor) {
        this.a = a6fVar;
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
    public final void b(zpa zpaVar) {
        ThreadPoolExecutor threadPoolExecutor = this.b;
        try {
            this.a.b(zpaVar);
        } finally {
            threadPoolExecutor.shutdown();
        }
    }
}
