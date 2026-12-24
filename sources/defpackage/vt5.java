package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
public final class vt5 implements Runnable {
    public final byte a;
    public final wt5 b;
    public final long c;
    public final long d;

    public vt5(wt5 wt5Var, long j, long j2, byte b) {
        this.a = b;
        this.b = wt5Var;
        this.c = j;
        this.d = j2;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                wt5 wt5Var = this.b;
                ConcurrentHashMap concurrentHashMap = wt5Var.i.u;
                String str = wt5Var.a;
                long j = this.c;
                long j2 = this.d;
                concurrentHashMap.put(str, new long[]{j, j2});
                bm.g3(new vt5(wt5Var, j, j2, (byte) 1));
                return;
            default:
                wt5 wt5Var2 = this.b;
                xw7.f(wt5Var2.h).k(144, wt5Var2.a, Long.valueOf(this.c), Long.valueOf(this.d));
                return;
        }
    }
}
