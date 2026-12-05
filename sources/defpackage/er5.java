package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
public final class er5 implements Runnable {
    public final byte a;
    public final fr5 b;
    public final long c;
    public final long d;

    public er5(fr5 fr5Var, long j, long j2, byte b) {
        this.a = b;
        this.b = fr5Var;
        this.c = j;
        this.d = j2;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                fr5 fr5Var = this.b;
                ConcurrentHashMap concurrentHashMap = fr5Var.h.u;
                String str = fr5Var.a.e;
                long j = this.c;
                long j2 = this.d;
                concurrentHashMap.put(str, new long[]{j, j2});
                pl.e3(new er5(fr5Var, j, j2, (byte) 1));
                return;
            default:
                yq5 yq5Var = this.b.a;
                rt7.f(yq5Var.o).k(144, yq5Var.e, Long.valueOf(this.c), Long.valueOf(this.d));
                return;
        }
    }
}
