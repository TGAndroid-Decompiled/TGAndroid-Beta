package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
public final class bp5 implements Runnable {
    public final byte a;
    public final cp5 b;
    public final long c;
    public final long d;

    public bp5(cp5 cp5Var, long j, long j2, byte b) {
        this.a = b;
        this.b = cp5Var;
        this.c = j;
        this.d = j2;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                cp5 cp5Var = this.b;
                ConcurrentHashMap concurrentHashMap = cp5Var.i.u;
                String str = cp5Var.a;
                long j = this.c;
                long j2 = this.d;
                concurrentHashMap.put(str, new long[]{j, j2});
                hl.d3(new bp5(cp5Var, j, j2, (byte) 1));
                return;
            default:
                cp5 cp5Var2 = this.b;
                lq7.f(cp5Var2.h).k(142, cp5Var2.a, Long.valueOf(this.c), Long.valueOf(this.d));
                return;
        }
    }
}
