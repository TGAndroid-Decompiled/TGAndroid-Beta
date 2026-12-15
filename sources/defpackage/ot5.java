package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
public final class ot5 implements Runnable {
    public final byte a;
    public final pt5 b;
    public final long c;
    public final long d;

    public ot5(pt5 pt5Var, long j, long j2, byte b) {
        this.a = b;
        this.b = pt5Var;
        this.c = j;
        this.d = j2;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                pt5 pt5Var = this.b;
                ConcurrentHashMap concurrentHashMap = pt5Var.h.u;
                String str = pt5Var.a.e;
                long j = this.c;
                long j2 = this.d;
                concurrentHashMap.put(str, new long[]{j, j2});
                bm.f3(new ot5(pt5Var, j, j2, (byte) 1));
                return;
            default:
                it5 it5Var = this.b.a;
                uv7.f(it5Var.o).k(144, it5Var.e, Long.valueOf(this.c), Long.valueOf(this.d));
                return;
        }
    }
}
