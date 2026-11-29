package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
public final class to5 implements Runnable {
    public final byte a;
    public final uo5 b;
    public final long c;
    public final long d;

    public to5(uo5 uo5Var, long j, long j2, byte b) {
        this.a = b;
        this.b = uo5Var;
        this.c = j;
        this.d = j2;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                uo5 uo5Var = this.b;
                ConcurrentHashMap concurrentHashMap = uo5Var.i.u;
                String str = uo5Var.a;
                long j = this.c;
                long j2 = this.d;
                concurrentHashMap.put(str, new long[]{j, j2});
                hm.c3(new to5(uo5Var, j, j2, (byte) 1));
                return;
            default:
                uo5 uo5Var2 = this.b;
                op7.f(uo5Var2.h).k(142, uo5Var2.a, Long.valueOf(this.c), Long.valueOf(this.d));
                return;
        }
    }
}
