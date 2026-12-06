package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
public final class hr5 implements Runnable {
    public final byte a;
    public final ir5 b;
    public final long c;
    public final long d;

    public hr5(ir5 ir5Var, long j, long j2, byte b) {
        this.a = b;
        this.b = ir5Var;
        this.c = j;
        this.d = j2;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                ir5 ir5Var = this.b;
                ConcurrentHashMap concurrentHashMap = ir5Var.i.u;
                String str = ir5Var.a;
                long j = this.c;
                long j2 = this.d;
                concurrentHashMap.put(str, new long[]{j, j2});
                ul.e3(new hr5(ir5Var, j, j2, (byte) 1));
                return;
            default:
                ir5 ir5Var2 = this.b;
                yt7.f(ir5Var2.h).k(144, ir5Var2.a, Long.valueOf(this.c), Long.valueOf(this.d));
                return;
        }
    }
}
