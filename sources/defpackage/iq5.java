package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
public final class iq5 implements Runnable {
    public final byte a;
    public final jq5 b;
    public final long c;
    public final long d;

    public iq5(jq5 jq5Var, long j, long j2, byte b) {
        this.a = b;
        this.b = jq5Var;
        this.c = j;
        this.d = j2;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                jq5 jq5Var = this.b;
                ConcurrentHashMap concurrentHashMap = jq5Var.i.u;
                String str = jq5Var.a;
                long j = this.c;
                long j2 = this.d;
                concurrentHashMap.put(str, new long[]{j, j2});
                pm.h3(new iq5(jq5Var, j, j2, (byte) 1));
                return;
            default:
                jq5 jq5Var2 = this.b;
                ws7.f(jq5Var2.h).k(144, jq5Var2.a, Long.valueOf(this.c), Long.valueOf(this.d));
                return;
        }
    }
}
