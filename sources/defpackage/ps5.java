package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
public final class ps5 implements Runnable {
    public final byte a;
    public final qs5 b;
    public final long c;
    public final long d;

    public ps5(qs5 qs5Var, long j, long j2, byte b) {
        this.a = b;
        this.b = qs5Var;
        this.c = j;
        this.d = j2;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                qs5 qs5Var = this.b;
                ConcurrentHashMap concurrentHashMap = qs5Var.h.u;
                String str = qs5Var.a.e;
                long j = this.c;
                long j2 = this.d;
                concurrentHashMap.put(str, new long[]{j, j2});
                bm.f3(new ps5(qs5Var, j, j2, (byte) 1));
                return;
            default:
                js5 js5Var = this.b.a;
                dv7.f(js5Var.o).k(144, js5Var.e, Long.valueOf(this.c), Long.valueOf(this.d));
                return;
        }
    }
}
