package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
public final class ks5 implements Runnable {
    public final byte a;
    public final ls5 b;
    public final long c;
    public final long d;

    public ks5(ls5 ls5Var, long j, long j2, byte b) {
        this.a = b;
        this.b = ls5Var;
        this.c = j;
        this.d = j2;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                ls5 ls5Var = this.b;
                ConcurrentHashMap concurrentHashMap = ls5Var.i.u;
                String str = ls5Var.a;
                long j = this.c;
                long j2 = this.d;
                concurrentHashMap.put(str, new long[]{j, j2});
                am.f3(new ks5(ls5Var, j, j2, (byte) 1));
                return;
            default:
                ls5 ls5Var2 = this.b;
                ru7.f(ls5Var2.h).k(144, ls5Var2.a, Long.valueOf(this.c), Long.valueOf(this.d));
                return;
        }
    }
}
