package defpackage;

import java.util.concurrent.ThreadPoolExecutor;
public final class rz3 extends qse {
    public final qse a;
    public final ThreadPoolExecutor b;

    public rz3(qse qseVar, ThreadPoolExecutor threadPoolExecutor) {
        this.a = qseVar;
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
    public final void b(zfa zfaVar) {
        ThreadPoolExecutor threadPoolExecutor = this.b;
        try {
            this.a.b(zfaVar);
        } finally {
            threadPoolExecutor.shutdown();
        }
    }
}
