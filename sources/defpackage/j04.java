package defpackage;

import java.util.concurrent.ThreadPoolExecutor;
public final class j04 extends fve {
    public final fve a;
    public final ThreadPoolExecutor b;

    public j04(fve fveVar, ThreadPoolExecutor threadPoolExecutor) {
        this.a = fveVar;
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
    public final void b(o9d o9dVar) {
        ThreadPoolExecutor threadPoolExecutor = this.b;
        try {
            this.a.b(o9dVar);
        } finally {
            threadPoolExecutor.shutdown();
        }
    }
}
