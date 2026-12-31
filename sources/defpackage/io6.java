package defpackage;

import java.util.concurrent.CountDownLatch;
public final class io6 {
    public int a;
    public int b;
    public long c;
    public volatile String g;
    public boolean e = true;
    public final CountDownLatch f = new CountDownLatch(1);
    public int d = 32768;

    public io6(int i) {
        this.b = i;
        this.a = i;
        this.c = i << 15;
    }
}
