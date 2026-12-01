package defpackage;

import java.util.concurrent.ThreadPoolExecutor;
public final class ry3 extends xpe {
    public final xpe a;
    public final ThreadPoolExecutor b;

    public ry3(xpe xpeVar, ThreadPoolExecutor threadPoolExecutor) {
        this.a = xpeVar;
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
    public final void b(sda sdaVar) {
        ThreadPoolExecutor threadPoolExecutor = this.b;
        try {
            this.a.b(sdaVar);
        } finally {
            threadPoolExecutor.shutdown();
        }
    }
}
