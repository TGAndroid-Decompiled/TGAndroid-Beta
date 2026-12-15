package defpackage;

import java.util.concurrent.ThreadPoolExecutor;
public final class k04 extends hve {
    public final hve a;
    public final ThreadPoolExecutor b;

    public k04(hve hveVar, ThreadPoolExecutor threadPoolExecutor) {
        this.a = hveVar;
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
    public final void b(q9d q9dVar) {
        ThreadPoolExecutor threadPoolExecutor = this.b;
        try {
            this.a.b(q9dVar);
        } finally {
            threadPoolExecutor.shutdown();
        }
    }
}
