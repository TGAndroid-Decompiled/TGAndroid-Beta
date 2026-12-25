package defpackage;

import java.util.concurrent.ThreadPoolExecutor;
public final class k44 extends j7f {
    public final j7f a;
    public final ThreadPoolExecutor b;

    public k44(j7f j7fVar, ThreadPoolExecutor threadPoolExecutor) {
        this.a = j7fVar;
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
    public final void b(qqa qqaVar) {
        ThreadPoolExecutor threadPoolExecutor = this.b;
        try {
            this.a.b(qqaVar);
        } finally {
            threadPoolExecutor.shutdown();
        }
    }
}
