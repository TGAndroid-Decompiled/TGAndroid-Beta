package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
public final class jy5 implements Runnable {
    public final byte a;
    public final ky5 b;
    public final long c;
    public final long d;

    public jy5(ky5 ky5Var, long j, long j2, byte b) {
        this.a = b;
        this.b = ky5Var;
        this.c = j;
        this.d = j2;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                ky5 ky5Var = this.b;
                ConcurrentHashMap concurrentHashMap = ky5Var.h.u;
                String str = ky5Var.a.e;
                long j = this.c;
                long j2 = this.d;
                concurrentHashMap.put(str, new long[]{j, j2});
                cm.f3(new jy5(ky5Var, j, j2, (byte) 1));
                return;
            default:
                dy5 dy5Var = this.b.a;
                v18.f(dy5Var.o).k(144, dy5Var.e, Long.valueOf(this.c), Long.valueOf(this.d));
                return;
        }
    }
}
