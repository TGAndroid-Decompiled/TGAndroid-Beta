package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
public final class it5 implements Runnable {
    public final byte a;
    public final jt5 b;
    public final long c;
    public final long d;

    public it5(jt5 jt5Var, long j, long j2, byte b) {
        this.a = b;
        this.b = jt5Var;
        this.c = j;
        this.d = j2;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                jt5 jt5Var = this.b;
                ConcurrentHashMap concurrentHashMap = jt5Var.i.u;
                String str = jt5Var.a;
                long j = this.c;
                long j2 = this.d;
                concurrentHashMap.put(str, new long[]{j, j2});
                bm.f3(new it5(jt5Var, j, j2, (byte) 1));
                return;
            default:
                jt5 jt5Var2 = this.b;
                sv7.f(jt5Var2.h).k(144, jt5Var2.a, Long.valueOf(this.c), Long.valueOf(this.d));
                return;
        }
    }
}
