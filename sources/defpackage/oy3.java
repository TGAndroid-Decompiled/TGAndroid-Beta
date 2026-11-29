package defpackage;

import java.util.concurrent.ThreadPoolExecutor;
public final class oy3 extends ene {
    public final ene a;
    public final ThreadPoolExecutor b;

    public oy3(ene eneVar, ThreadPoolExecutor threadPoolExecutor) {
        this.a = eneVar;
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
    public final void b(nba nbaVar) {
        ThreadPoolExecutor threadPoolExecutor = this.b;
        try {
            this.a.b(nbaVar);
        } finally {
            threadPoolExecutor.shutdown();
        }
    }
}
