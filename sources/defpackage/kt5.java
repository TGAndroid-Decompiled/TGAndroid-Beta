package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
public final class kt5 implements Runnable {
    public final byte a;
    public final lt5 b;
    public final long c;
    public final long d;

    public kt5(lt5 lt5Var, long j, long j2, byte b) {
        this.a = b;
        this.b = lt5Var;
        this.c = j;
        this.d = j2;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                lt5 lt5Var = this.b;
                ConcurrentHashMap concurrentHashMap = lt5Var.i.u;
                String str = lt5Var.a;
                long j = this.c;
                long j2 = this.d;
                concurrentHashMap.put(str, new long[]{j, j2});
                bm.f3(new kt5(lt5Var, j, j2, (byte) 1));
                return;
            default:
                lt5 lt5Var2 = this.b;
                uv7.f(lt5Var2.h).k(144, lt5Var2.a, Long.valueOf(this.c), Long.valueOf(this.d));
                return;
        }
    }
}
