package defpackage;

import java.util.concurrent.ThreadPoolExecutor;
public final class e14 extends xih {
    public final xih a;
    public final ThreadPoolExecutor b;

    public e14(xih xihVar, ThreadPoolExecutor threadPoolExecutor) {
        this.a = xihVar;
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
    public final void b(fha fhaVar) {
        ThreadPoolExecutor threadPoolExecutor = this.b;
        try {
            this.a.b(fhaVar);
        } finally {
            threadPoolExecutor.shutdown();
        }
    }
}
