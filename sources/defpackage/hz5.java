package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
public final class hz5 implements Runnable {
    public final byte a;
    public final iz5 b;
    public final long c;
    public final long d;

    public hz5(iz5 iz5Var, long j, long j2, byte b) {
        this.a = b;
        this.b = iz5Var;
        this.c = j;
        this.d = j2;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                iz5 iz5Var = this.b;
                ConcurrentHashMap concurrentHashMap = iz5Var.h.u;
                String str = iz5Var.a.e;
                long j = this.c;
                long j2 = this.d;
                concurrentHashMap.put(str, new long[]{j, j2});
                an.h3(new hz5(iz5Var, j, j2, (byte) 1));
                return;
            default:
                bz5 bz5Var = this.b.a;
                e38.f(bz5Var.o).k(144, bz5Var.e, Long.valueOf(this.c), Long.valueOf(this.d));
                return;
        }
    }
}
