package defpackage;

import java.util.concurrent.ThreadPoolExecutor;
public final class h44 extends yrg {
    public final yrg a;
    public final ThreadPoolExecutor b;

    public h44(yrg yrgVar, ThreadPoolExecutor threadPoolExecutor) {
        this.a = yrgVar;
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
    public final void b(t5f t5fVar) {
        ThreadPoolExecutor threadPoolExecutor = this.b;
        try {
            this.a.b(t5fVar);
        } finally {
            threadPoolExecutor.shutdown();
        }
    }
}
