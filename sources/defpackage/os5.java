package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
public final class os5 implements Runnable {
    public final byte a;
    public final ps5 b;
    public final long c;
    public final long d;

    public os5(ps5 ps5Var, long j, long j2, byte b) {
        this.a = b;
        this.b = ps5Var;
        this.c = j;
        this.d = j2;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                ps5 ps5Var = this.b;
                ConcurrentHashMap concurrentHashMap = ps5Var.h.u;
                String str = ps5Var.a.e;
                long j = this.c;
                long j2 = this.d;
                concurrentHashMap.put(str, new long[]{j, j2});
                am.f3(new os5(ps5Var, j, j2, (byte) 1));
                return;
            default:
                is5 is5Var = this.b.a;
                ru7.f(is5Var.o).k(144, is5Var.e, Long.valueOf(this.c), Long.valueOf(this.d));
                return;
        }
    }
}
