package defpackage;

import java.util.concurrent.ThreadPoolExecutor;
public final class ry3 extends tpe {
    public final tpe a;
    public final ThreadPoolExecutor b;

    public ry3(tpe tpeVar, ThreadPoolExecutor threadPoolExecutor) {
        this.a = tpeVar;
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
    public final void b(oda odaVar) {
        ThreadPoolExecutor threadPoolExecutor = this.b;
        try {
            this.a.b(odaVar);
        } finally {
            threadPoolExecutor.shutdown();
        }
    }
}
