package defpackage;

import java.util.concurrent.atomic.AtomicInteger;
public final class l8g {
    public final long a;
    public long b;
    public long c;
    public final AtomicInteger d;
    public final byte e;

    public l8g(z10 z10Var) {
        this.e = z10Var.a;
        long currentTimeMillis = System.currentTimeMillis();
        this.a = currentTimeMillis;
        this.b = currentTimeMillis;
        this.d = new AtomicInteger(1);
    }
}
