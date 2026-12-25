package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
public final class iz5 implements Runnable {
    public final byte a;
    public final jz5 b;
    public final long c;
    public final long d;

    public iz5(jz5 jz5Var, long j, long j2, byte b) {
        this.a = b;
        this.b = jz5Var;
        this.c = j;
        this.d = j2;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                jz5 jz5Var = this.b;
                ConcurrentHashMap concurrentHashMap = jz5Var.i.u;
                String str = jz5Var.a;
                long j = this.c;
                long j2 = this.d;
                concurrentHashMap.put(str, new long[]{j, j2});
                cn.g3(new iz5(jz5Var, j, j2, (byte) 1));
                return;
            default:
                jz5 jz5Var2 = this.b;
                v28.f(jz5Var2.h).k(144, jz5Var2.a, Long.valueOf(this.c), Long.valueOf(this.d));
                return;
        }
    }
}
