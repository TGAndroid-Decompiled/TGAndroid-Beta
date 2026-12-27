package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
public final class dz5 implements Runnable {
    public final byte a;
    public final ez5 b;
    public final long c;
    public final long d;

    public dz5(ez5 ez5Var, long j, long j2, byte b) {
        this.a = b;
        this.b = ez5Var;
        this.c = j;
        this.d = j2;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                ez5 ez5Var = this.b;
                ConcurrentHashMap concurrentHashMap = ez5Var.i.u;
                String str = ez5Var.a;
                long j = this.c;
                long j2 = this.d;
                concurrentHashMap.put(str, new long[]{j, j2});
                an.h3(new dz5(ez5Var, j, j2, (byte) 1));
                return;
            default:
                ez5 ez5Var2 = this.b;
                e38.f(ez5Var2.h).k(144, ez5Var2.a, Long.valueOf(this.c), Long.valueOf(this.d));
                return;
        }
    }
}
