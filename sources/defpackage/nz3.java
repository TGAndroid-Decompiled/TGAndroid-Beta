package defpackage;

import java.util.concurrent.ThreadPoolExecutor;
public final class nz3 extends lse {
    public final lse a;
    public final ThreadPoolExecutor b;

    public nz3(lse lseVar, ThreadPoolExecutor threadPoolExecutor) {
        this.a = lseVar;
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
    public final void b(ofa ofaVar) {
        ThreadPoolExecutor threadPoolExecutor = this.b;
        try {
            this.a.b(ofaVar);
        } finally {
            threadPoolExecutor.shutdown();
        }
    }
}
