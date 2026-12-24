package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
public final class qz5 implements Runnable {
    public final byte a;
    public final rz5 b;
    public final long c;
    public final long d;

    public qz5(rz5 rz5Var, long j, long j2, byte b) {
        this.a = b;
        this.b = rz5Var;
        this.c = j;
        this.d = j2;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                rz5 rz5Var = this.b;
                ConcurrentHashMap concurrentHashMap = rz5Var.h.u;
                String str = rz5Var.a.e;
                long j = this.c;
                long j2 = this.d;
                concurrentHashMap.put(str, new long[]{j, j2});
                cn.g3(new qz5(rz5Var, j, j2, (byte) 1));
                return;
            default:
                kz5 kz5Var = this.b.a;
                j38.f(kz5Var.o).k(144, kz5Var.e, Long.valueOf(this.c), Long.valueOf(this.d));
                return;
        }
    }
}
