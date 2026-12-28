package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
public final class nt5 implements Runnable {
    public final byte a;
    public final ot5 b;
    public final long c;
    public final long d;

    public nt5(ot5 ot5Var, long j, long j2, byte b) {
        this.a = b;
        this.b = ot5Var;
        this.c = j;
        this.d = j2;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                ot5 ot5Var = this.b;
                ConcurrentHashMap concurrentHashMap = ot5Var.i.u;
                String str = ot5Var.a;
                long j = this.c;
                long j2 = this.d;
                concurrentHashMap.put(str, new long[]{j, j2});
                nm.h3(new nt5(ot5Var, j, j2, (byte) 1));
                return;
            default:
                ot5 ot5Var2 = this.b;
                yv7.f(ot5Var2.h).k(144, ot5Var2.a, Long.valueOf(this.c), Long.valueOf(this.d));
                return;
        }
    }
}
