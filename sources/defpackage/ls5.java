package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
public final class ls5 implements Runnable {
    public final byte a;
    public final ms5 b;
    public final long c;
    public final long d;

    public ls5(ms5 ms5Var, long j, long j2, byte b) {
        this.a = b;
        this.b = ms5Var;
        this.c = j;
        this.d = j2;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                ms5 ms5Var = this.b;
                ConcurrentHashMap concurrentHashMap = ms5Var.i.u;
                String str = ms5Var.a;
                long j = this.c;
                long j2 = this.d;
                concurrentHashMap.put(str, new long[]{j, j2});
                bm.f3(new ls5(ms5Var, j, j2, (byte) 1));
                return;
            default:
                ms5 ms5Var2 = this.b;
                dv7.f(ms5Var2.h).k(144, ms5Var2.a, Long.valueOf(this.c), Long.valueOf(this.d));
                return;
        }
    }
}
