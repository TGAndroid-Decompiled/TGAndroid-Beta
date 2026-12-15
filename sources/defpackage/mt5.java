package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
public final class mt5 implements Runnable {
    public final byte a;
    public final nt5 b;
    public final long c;
    public final long d;

    public mt5(nt5 nt5Var, long j, long j2, byte b) {
        this.a = b;
        this.b = nt5Var;
        this.c = j;
        this.d = j2;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                nt5 nt5Var = this.b;
                ConcurrentHashMap concurrentHashMap = nt5Var.h.u;
                String str = nt5Var.a.e;
                long j = this.c;
                long j2 = this.d;
                concurrentHashMap.put(str, new long[]{j, j2});
                bm.f3(new mt5(nt5Var, j, j2, (byte) 1));
                return;
            default:
                gt5 gt5Var = this.b.a;
                sv7.f(gt5Var.o).k(144, gt5Var.e, Long.valueOf(this.c), Long.valueOf(this.d));
                return;
        }
    }
}
