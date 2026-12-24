package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
public final class mz5 implements Runnable {
    public final byte a;
    public final nz5 b;
    public final long c;
    public final long d;

    public mz5(nz5 nz5Var, long j, long j2, byte b) {
        this.a = b;
        this.b = nz5Var;
        this.c = j;
        this.d = j2;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                nz5 nz5Var = this.b;
                ConcurrentHashMap concurrentHashMap = nz5Var.i.u;
                String str = nz5Var.a;
                long j = this.c;
                long j2 = this.d;
                concurrentHashMap.put(str, new long[]{j, j2});
                cn.g3(new mz5(nz5Var, j, j2, (byte) 1));
                return;
            default:
                nz5 nz5Var2 = this.b;
                j38.f(nz5Var2.h).k(144, nz5Var2.a, Long.valueOf(this.c), Long.valueOf(this.d));
                return;
        }
    }
}
