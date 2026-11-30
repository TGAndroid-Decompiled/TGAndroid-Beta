package defpackage;

import java.util.concurrent.ThreadPoolExecutor;
public final class ux3 extends qoe {
    public final qoe a;
    public final ThreadPoolExecutor b;

    public ux3(qoe qoeVar, ThreadPoolExecutor threadPoolExecutor) {
        this.a = qoeVar;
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
    public final void b(nca ncaVar) {
        ThreadPoolExecutor threadPoolExecutor = this.b;
        try {
            this.a.b(ncaVar);
        } finally {
            threadPoolExecutor.shutdown();
        }
    }
}
