package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
public final class fp5 implements Runnable {
    public final byte a;
    public final gp5 b;
    public final long c;
    public final long d;

    public fp5(gp5 gp5Var, long j, long j2, byte b) {
        this.a = b;
        this.b = gp5Var;
        this.c = j;
        this.d = j2;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                gp5 gp5Var = this.b;
                ConcurrentHashMap concurrentHashMap = gp5Var.h.u;
                String str = gp5Var.a.e;
                long j = this.c;
                long j2 = this.d;
                concurrentHashMap.put(str, new long[]{j, j2});
                hl.d3(new fp5(gp5Var, j, j2, (byte) 1));
                return;
            default:
                zo5 zo5Var = this.b.a;
                lq7.f(zo5Var.o).k(142, zo5Var.e, Long.valueOf(this.c), Long.valueOf(this.d));
                return;
        }
    }
}
