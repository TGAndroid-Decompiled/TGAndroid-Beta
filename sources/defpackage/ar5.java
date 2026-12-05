package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
public final class ar5 implements Runnable {
    public final byte a;
    public final br5 b;
    public final long c;
    public final long d;

    public ar5(br5 br5Var, long j, long j2, byte b) {
        this.a = b;
        this.b = br5Var;
        this.c = j;
        this.d = j2;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                br5 br5Var = this.b;
                ConcurrentHashMap concurrentHashMap = br5Var.i.u;
                String str = br5Var.a;
                long j = this.c;
                long j2 = this.d;
                concurrentHashMap.put(str, new long[]{j, j2});
                pl.e3(new ar5(br5Var, j, j2, (byte) 1));
                return;
            default:
                br5 br5Var2 = this.b;
                rt7.f(br5Var2.h).k(144, br5Var2.a, Long.valueOf(this.c), Long.valueOf(this.d));
                return;
        }
    }
}
