package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
public final class tt5 implements Runnable {
    public final byte a;
    public final ut5 b;
    public final long c;
    public final long d;

    public tt5(ut5 ut5Var, long j, long j2, byte b) {
        this.a = b;
        this.b = ut5Var;
        this.c = j;
        this.d = j2;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                ut5 ut5Var = this.b;
                ConcurrentHashMap concurrentHashMap = ut5Var.h.u;
                String str = ut5Var.a.e;
                long j = this.c;
                long j2 = this.d;
                concurrentHashMap.put(str, new long[]{j, j2});
                nm.h3(new tt5(ut5Var, j, j2, (byte) 1));
                return;
            default:
                nt5 nt5Var = this.b.a;
                ex7.f(nt5Var.o).k(144, nt5Var.e, Long.valueOf(this.c), Long.valueOf(this.d));
                return;
        }
    }
}
