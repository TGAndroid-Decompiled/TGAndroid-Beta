package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
public final class ht5 implements Runnable {
    public final byte a;
    public final it5 b;
    public final long c;
    public final long d;

    public ht5(it5 it5Var, long j, long j2, byte b) {
        this.a = b;
        this.b = it5Var;
        this.c = j;
        this.d = j2;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                it5 it5Var = this.b;
                ConcurrentHashMap concurrentHashMap = it5Var.i.u;
                String str = it5Var.a;
                long j = this.c;
                long j2 = this.d;
                concurrentHashMap.put(str, new long[]{j, j2});
                bm.f3(new ht5(it5Var, j, j2, (byte) 1));
                return;
            default:
                it5 it5Var2 = this.b;
                rv7.f(it5Var2.h).k(144, it5Var2.a, Long.valueOf(this.c), Long.valueOf(this.d));
                return;
        }
    }
}
