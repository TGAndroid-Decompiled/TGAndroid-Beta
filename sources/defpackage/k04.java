package defpackage;

import java.util.concurrent.ThreadPoolExecutor;
public final class k04 extends mye {
    public final mye a;
    public final ThreadPoolExecutor b;

    public k04(mye myeVar, ThreadPoolExecutor threadPoolExecutor) {
        this.a = myeVar;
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
    public final void b(xcd xcdVar) {
        ThreadPoolExecutor threadPoolExecutor = this.b;
        try {
            this.a.b(xcdVar);
        } finally {
            threadPoolExecutor.shutdown();
        }
    }
}
