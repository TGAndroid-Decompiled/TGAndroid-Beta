package defpackage;

import java.util.concurrent.ThreadPoolExecutor;
public final class lz3 extends vqe {
    public final vqe a;
    public final ThreadPoolExecutor b;

    public lz3(vqe vqeVar, ThreadPoolExecutor threadPoolExecutor) {
        this.a = vqeVar;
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
    public final void b(gea geaVar) {
        ThreadPoolExecutor threadPoolExecutor = this.b;
        try {
            this.a.b(geaVar);
        } finally {
            threadPoolExecutor.shutdown();
        }
    }
}
