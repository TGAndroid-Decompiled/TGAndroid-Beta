package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
public final class jt5 implements Runnable {
    public final byte a;
    public final kt5 b;
    public final long c;
    public final long d;

    public jt5(kt5 kt5Var, long j, long j2, byte b) {
        this.a = b;
        this.b = kt5Var;
        this.c = j;
        this.d = j2;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                kt5 kt5Var = this.b;
                ConcurrentHashMap concurrentHashMap = kt5Var.h.u;
                String str = kt5Var.a.e;
                long j = this.c;
                long j2 = this.d;
                concurrentHashMap.put(str, new long[]{j, j2});
                bm.f3(new jt5(kt5Var, j, j2, (byte) 1));
                return;
            default:
                dt5 dt5Var = this.b.a;
                ov7.f(dt5Var.o).k(144, dt5Var.e, Long.valueOf(this.c), Long.valueOf(this.d));
                return;
        }
    }
}
