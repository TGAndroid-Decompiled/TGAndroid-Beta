package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
public final class sq5 implements Runnable {
    public final byte a;
    public final tq5 b;
    public final long c;
    public final long d;

    public sq5(tq5 tq5Var, long j, long j2, byte b) {
        this.a = b;
        this.b = tq5Var;
        this.c = j;
        this.d = j2;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                tq5 tq5Var = this.b;
                ConcurrentHashMap concurrentHashMap = tq5Var.i.u;
                String str = tq5Var.a;
                long j = this.c;
                long j2 = this.d;
                concurrentHashMap.put(str, new long[]{j, j2});
                ol.d3(new sq5(tq5Var, j, j2, (byte) 1));
                return;
            default:
                tq5 tq5Var2 = this.b;
                es7.f(tq5Var2.h).k(142, tq5Var2.a, Long.valueOf(this.c), Long.valueOf(this.d));
                return;
        }
    }
}
