package defpackage;

import java.util.concurrent.ThreadPoolExecutor;
public final class lz3 extends wqe {
    public final wqe a;
    public final ThreadPoolExecutor b;

    public lz3(wqe wqeVar, ThreadPoolExecutor threadPoolExecutor) {
        this.a = wqeVar;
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
    public final void b(hea heaVar) {
        ThreadPoolExecutor threadPoolExecutor = this.b;
        try {
            this.a.b(heaVar);
        } finally {
            threadPoolExecutor.shutdown();
        }
    }
}
