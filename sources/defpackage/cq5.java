package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
public final class cq5 implements Runnable {
    public final byte a;
    public final dq5 b;
    public final long c;
    public final long d;

    public cq5(dq5 dq5Var, long j, long j2, byte b) {
        this.a = b;
        this.b = dq5Var;
        this.c = j;
        this.d = j2;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                dq5 dq5Var = this.b;
                ConcurrentHashMap concurrentHashMap = dq5Var.h.u;
                String str = dq5Var.a.e;
                long j = this.c;
                long j2 = this.d;
                concurrentHashMap.put(str, new long[]{j, j2});
                gl.d3(new cq5(dq5Var, j, j2, (byte) 1));
                return;
            default:
                wp5 wp5Var = this.b.a;
                nr7.f(wp5Var.o).k(142, wp5Var.e, Long.valueOf(this.c), Long.valueOf(this.d));
                return;
        }
    }
}
