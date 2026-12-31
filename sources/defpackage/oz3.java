package defpackage;

import java.util.concurrent.ThreadPoolExecutor;
public final class oz3 extends svh {
    public final svh a;
    public final ThreadPoolExecutor b;

    public oz3(svh svhVar, ThreadPoolExecutor threadPoolExecutor) {
        this.a = svhVar;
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
    public final void b(sca scaVar) {
        ThreadPoolExecutor threadPoolExecutor = this.b;
        try {
            this.a.b(scaVar);
        } finally {
            threadPoolExecutor.shutdown();
        }
    }
}
