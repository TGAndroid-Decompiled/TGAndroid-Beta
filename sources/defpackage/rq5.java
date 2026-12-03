package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
public final class rq5 implements Runnable {
    public final byte a;
    public final sq5 b;
    public final long c;
    public final long d;

    public rq5(sq5 sq5Var, long j, long j2, byte b) {
        this.a = b;
        this.b = sq5Var;
        this.c = j;
        this.d = j2;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                sq5 sq5Var = this.b;
                ConcurrentHashMap concurrentHashMap = sq5Var.i.u;
                String str = sq5Var.a;
                long j = this.c;
                long j2 = this.d;
                concurrentHashMap.put(str, new long[]{j, j2});
                ol.d3(new rq5(sq5Var, j, j2, (byte) 1));
                return;
            default:
                sq5 sq5Var2 = this.b;
                ds7.f(sq5Var2.h).k(142, sq5Var2.a, Long.valueOf(this.c), Long.valueOf(this.d));
                return;
        }
    }
}
