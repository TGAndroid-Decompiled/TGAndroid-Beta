package defpackage;

import java.util.concurrent.ThreadPoolExecutor;
public final class f14 extends pmh {
    public final pmh a;
    public final ThreadPoolExecutor b;

    public f14(pmh pmhVar, ThreadPoolExecutor threadPoolExecutor) {
        this.a = pmhVar;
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
    public final void b(zia ziaVar) {
        ThreadPoolExecutor threadPoolExecutor = this.b;
        try {
            this.a.b(ziaVar);
        } finally {
            threadPoolExecutor.shutdown();
        }
    }
}
