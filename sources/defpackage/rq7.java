package defpackage;

import java.util.concurrent.CountDownLatch;
public final class rq7 implements Runnable {
    public final byte a;
    public final qs7 b;
    public final long c;
    public final boolean[] d;
    public final CountDownLatch e;

    public rq7(qs7 qs7Var, long j, boolean[] zArr, CountDownLatch countDownLatch, byte b) {
        this.a = b;
        this.b = qs7Var;
        this.c = j;
        this.d = zArr;
        this.e = countDownLatch;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rq7.run():void");
    }
}
