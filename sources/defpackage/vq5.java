package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
public final class vq5 implements Runnable {
    public final byte a;
    public final wq5 b;
    public final long c;
    public final long d;

    public vq5(wq5 wq5Var, long j, long j2, byte b) {
        this.a = b;
        this.b = wq5Var;
        this.c = j;
        this.d = j2;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                wq5 wq5Var = this.b;
                ConcurrentHashMap concurrentHashMap = wq5Var.h.u;
                String str = wq5Var.a.e;
                long j = this.c;
                long j2 = this.d;
                concurrentHashMap.put(str, new long[]{j, j2});
                ol.d3(new vq5(wq5Var, j, j2, (byte) 1));
                return;
            default:
                pq5 pq5Var = this.b.a;
                ds7.f(pq5Var.o).k(142, pq5Var.e, Long.valueOf(this.c), Long.valueOf(this.d));
                return;
        }
    }
}
