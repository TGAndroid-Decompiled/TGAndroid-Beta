package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
public final class pt5 implements Runnable {
    public final byte a;
    public final qt5 b;
    public final long c;
    public final long d;

    public pt5(qt5 qt5Var, long j, long j2, byte b) {
        this.a = b;
        this.b = qt5Var;
        this.c = j;
        this.d = j2;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                qt5 qt5Var = this.b;
                ConcurrentHashMap concurrentHashMap = qt5Var.i.u;
                String str = qt5Var.a;
                long j = this.c;
                long j2 = this.d;
                concurrentHashMap.put(str, new long[]{j, j2});
                nm.h3(new pt5(qt5Var, j, j2, (byte) 1));
                return;
            default:
                qt5 qt5Var2 = this.b;
                ex7.f(qt5Var2.h).k(144, qt5Var2.a, Long.valueOf(this.c), Long.valueOf(this.d));
                return;
        }
    }
}
