package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
public final class lt5 implements Runnable {
    public final byte a;
    public final mt5 b;
    public final long c;
    public final long d;

    public lt5(mt5 mt5Var, long j, long j2, byte b) {
        this.a = b;
        this.b = mt5Var;
        this.c = j;
        this.d = j2;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                mt5 mt5Var = this.b;
                ConcurrentHashMap concurrentHashMap = mt5Var.h.u;
                String str = mt5Var.a.e;
                long j = this.c;
                long j2 = this.d;
                concurrentHashMap.put(str, new long[]{j, j2});
                bm.f3(new lt5(mt5Var, j, j2, (byte) 1));
                return;
            default:
                ft5 ft5Var = this.b.a;
                rv7.f(ft5Var.o).k(144, ft5Var.e, Long.valueOf(this.c), Long.valueOf(this.d));
                return;
        }
    }
}
