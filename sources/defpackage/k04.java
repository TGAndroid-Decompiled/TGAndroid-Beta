package defpackage;

import java.util.concurrent.ThreadPoolExecutor;
public final class k04 extends jve {
    public final jve a;
    public final ThreadPoolExecutor b;

    public k04(jve jveVar, ThreadPoolExecutor threadPoolExecutor) {
        this.a = jveVar;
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
    public final void b(s9d s9dVar) {
        ThreadPoolExecutor threadPoolExecutor = this.b;
        try {
            this.a.b(s9dVar);
        } finally {
            threadPoolExecutor.shutdown();
        }
    }
}
