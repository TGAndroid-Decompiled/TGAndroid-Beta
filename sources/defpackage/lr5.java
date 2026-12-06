package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
public final class lr5 implements Runnable {
    public final byte a;
    public final mr5 b;
    public final long c;
    public final long d;

    public lr5(mr5 mr5Var, long j, long j2, byte b) {
        this.a = b;
        this.b = mr5Var;
        this.c = j;
        this.d = j2;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                mr5 mr5Var = this.b;
                ConcurrentHashMap concurrentHashMap = mr5Var.h.u;
                String str = mr5Var.a.e;
                long j = this.c;
                long j2 = this.d;
                concurrentHashMap.put(str, new long[]{j, j2});
                ul.e3(new lr5(mr5Var, j, j2, (byte) 1));
                return;
            default:
                fr5 fr5Var = this.b.a;
                yt7.f(fr5Var.o).k(144, fr5Var.e, Long.valueOf(this.c), Long.valueOf(this.d));
                return;
        }
    }
}
