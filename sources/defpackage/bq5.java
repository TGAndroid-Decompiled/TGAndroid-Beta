package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
public final class bq5 implements Runnable {
    public final byte a;
    public final cq5 b;
    public final long c;
    public final long d;

    public bq5(cq5 cq5Var, long j, long j2, byte b) {
        this.a = b;
        this.b = cq5Var;
        this.c = j;
        this.d = j2;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                cq5 cq5Var = this.b;
                ConcurrentHashMap concurrentHashMap = cq5Var.h.u;
                String str = cq5Var.a.e;
                long j = this.c;
                long j2 = this.d;
                concurrentHashMap.put(str, new long[]{j, j2});
                gl.d3(new bq5(cq5Var, j, j2, (byte) 1));
                return;
            default:
                vp5 vp5Var = this.b.a;
                kr7.f(vp5Var.o).k(142, vp5Var.e, Long.valueOf(this.c), Long.valueOf(this.d));
                return;
        }
    }
}
