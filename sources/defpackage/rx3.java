package defpackage;

import java.util.concurrent.ThreadPoolExecutor;
public final class rx3 extends ome {
    public final ome a;
    public final ThreadPoolExecutor b;

    public rx3(ome omeVar, ThreadPoolExecutor threadPoolExecutor) {
        this.a = omeVar;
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
    public final void b(hba hbaVar) {
        ThreadPoolExecutor threadPoolExecutor = this.b;
        try {
            this.a.b(hbaVar);
        } finally {
            threadPoolExecutor.shutdown();
        }
    }
}
