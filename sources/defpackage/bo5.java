package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
public final class bo5 implements Runnable {
    public final byte a;
    public final co5 b;
    public final long c;
    public final long d;

    public bo5(co5 co5Var, long j, long j2, byte b) {
        this.a = b;
        this.b = co5Var;
        this.c = j;
        this.d = j2;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                co5 co5Var = this.b;
                ConcurrentHashMap concurrentHashMap = co5Var.h.u;
                String str = co5Var.a.e;
                long j = this.c;
                long j2 = this.d;
                concurrentHashMap.put(str, new long[]{j, j2});
                gl.d3(new bo5(co5Var, j, j2, (byte) 1));
                return;
            default:
                vn5 vn5Var = this.b.a;
                ep7.f(vn5Var.o).k(142, vn5Var.e, Long.valueOf(this.c), Long.valueOf(this.d));
                return;
        }
    }
}
