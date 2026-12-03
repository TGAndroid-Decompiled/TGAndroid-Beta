package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
public final class tq5 implements Runnable {
    public final byte a;
    public final uq5 b;
    public final long c;
    public final long d;

    public tq5(uq5 uq5Var, long j, long j2, byte b) {
        this.a = b;
        this.b = uq5Var;
        this.c = j;
        this.d = j2;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                uq5 uq5Var = this.b;
                ConcurrentHashMap concurrentHashMap = uq5Var.i.u;
                String str = uq5Var.a;
                long j = this.c;
                long j2 = this.d;
                concurrentHashMap.put(str, new long[]{j, j2});
                pl.e3(new tq5(uq5Var, j, j2, (byte) 1));
                return;
            default:
                uq5 uq5Var2 = this.b;
                es7.f(uq5Var2.h).k(142, uq5Var2.a, Long.valueOf(this.c), Long.valueOf(this.d));
                return;
        }
    }
}
