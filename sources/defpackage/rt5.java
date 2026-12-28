package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
public final class rt5 implements Runnable {
    public final byte a;
    public final st5 b;
    public final long c;
    public final long d;

    public rt5(st5 st5Var, long j, long j2, byte b) {
        this.a = b;
        this.b = st5Var;
        this.c = j;
        this.d = j2;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                st5 st5Var = this.b;
                ConcurrentHashMap concurrentHashMap = st5Var.h.u;
                String str = st5Var.a.e;
                long j = this.c;
                long j2 = this.d;
                concurrentHashMap.put(str, new long[]{j, j2});
                nm.h3(new rt5(st5Var, j, j2, (byte) 1));
                return;
            default:
                lt5 lt5Var = this.b.a;
                yv7.f(lt5Var.o).k(144, lt5Var.e, Long.valueOf(this.c), Long.valueOf(this.d));
                return;
        }
    }
}
