package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
public final class fy5 implements Runnable {
    public final byte a;
    public final gy5 b;
    public final long c;
    public final long d;

    public fy5(gy5 gy5Var, long j, long j2, byte b) {
        this.a = b;
        this.b = gy5Var;
        this.c = j;
        this.d = j2;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                gy5 gy5Var = this.b;
                ConcurrentHashMap concurrentHashMap = gy5Var.i.u;
                String str = gy5Var.a;
                long j = this.c;
                long j2 = this.d;
                concurrentHashMap.put(str, new long[]{j, j2});
                cm.f3(new fy5(gy5Var, j, j2, (byte) 1));
                return;
            default:
                gy5 gy5Var2 = this.b;
                v18.f(gy5Var2.h).k(144, gy5Var2.a, Long.valueOf(this.c), Long.valueOf(this.d));
                return;
        }
    }
}
