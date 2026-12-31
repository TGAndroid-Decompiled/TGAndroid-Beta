package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
public final class mq5 implements Runnable {
    public final byte a;
    public final nq5 b;
    public final long c;
    public final long d;

    public mq5(nq5 nq5Var, long j, long j2, byte b) {
        this.a = b;
        this.b = nq5Var;
        this.c = j;
        this.d = j2;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                nq5 nq5Var = this.b;
                ConcurrentHashMap concurrentHashMap = nq5Var.h.u;
                String str = nq5Var.a.e;
                long j = this.c;
                long j2 = this.d;
                concurrentHashMap.put(str, new long[]{j, j2});
                pm.h3(new mq5(nq5Var, j, j2, (byte) 1));
                return;
            default:
                gq5 gq5Var = this.b.a;
                ws7.f(gq5Var.o).k(144, gq5Var.e, Long.valueOf(this.c), Long.valueOf(this.d));
                return;
        }
    }
}
