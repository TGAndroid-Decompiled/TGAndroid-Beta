package defpackage;

import java.util.concurrent.ThreadPoolExecutor;
public final class sy3 extends wpe {
    public final wpe a;
    public final ThreadPoolExecutor b;

    public sy3(wpe wpeVar, ThreadPoolExecutor threadPoolExecutor) {
        this.a = wpeVar;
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
    public final void b(rda rdaVar) {
        ThreadPoolExecutor threadPoolExecutor = this.b;
        try {
            this.a.b(rdaVar);
        } finally {
            threadPoolExecutor.shutdown();
        }
    }
}
