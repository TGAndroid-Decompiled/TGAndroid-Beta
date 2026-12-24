package defpackage;

import java.util.concurrent.ThreadPoolExecutor;
public final class m44 extends n8f {
    public final n8f a;
    public final ThreadPoolExecutor b;

    public m44(n8f n8fVar, ThreadPoolExecutor threadPoolExecutor) {
        this.a = n8fVar;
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
    public final void b(qra qraVar) {
        ThreadPoolExecutor threadPoolExecutor = this.b;
        try {
            this.a.b(qraVar);
        } finally {
            threadPoolExecutor.shutdown();
        }
    }
}
