package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
public final class ft5 implements Runnable {
    public final byte a;
    public final gt5 b;
    public final long c;
    public final long d;

    public ft5(gt5 gt5Var, long j, long j2, byte b) {
        this.a = b;
        this.b = gt5Var;
        this.c = j;
        this.d = j2;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                gt5 gt5Var = this.b;
                ConcurrentHashMap concurrentHashMap = gt5Var.i.u;
                String str = gt5Var.a;
                long j = this.c;
                long j2 = this.d;
                concurrentHashMap.put(str, new long[]{j, j2});
                bm.f3(new ft5(gt5Var, j, j2, (byte) 1));
                return;
            default:
                gt5 gt5Var2 = this.b;
                ov7.f(gt5Var2.h).k(144, gt5Var2.a, Long.valueOf(this.c), Long.valueOf(this.d));
                return;
        }
    }
}
