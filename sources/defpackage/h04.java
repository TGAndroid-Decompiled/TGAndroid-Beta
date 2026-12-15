package defpackage;

import java.util.concurrent.ThreadPoolExecutor;
public final class h04 extends vue {
    public final vue a;
    public final ThreadPoolExecutor b;

    public h04(vue vueVar, ThreadPoolExecutor threadPoolExecutor) {
        this.a = vueVar;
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
    public final void b(f9d f9dVar) {
        ThreadPoolExecutor threadPoolExecutor = this.b;
        try {
            this.a.b(f9dVar);
        } finally {
            threadPoolExecutor.shutdown();
        }
    }
}
