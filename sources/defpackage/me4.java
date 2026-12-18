package defpackage;

import java.util.Locale;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
public final class me4 implements oyc {
    public final byte a;
    public final oe4 b;

    public me4(oe4 oe4Var, byte b) {
        this.a = b;
        this.b = oe4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        oe4 oe4Var = this.b;
        switch (b) {
            case 0:
                oe4Var.O = false;
                return;
            case 1:
                if (oe4Var.L) {
                    oe4Var.O = true;
                }
                if (oe4Var.s.isEmpty() && oe4Var.J == null) {
                    lh3 lh3Var = oe4Var.e;
                    lh3Var.getClass();
                    lh3Var.b();
                    nd3.c();
                    ScheduledFuture scheduledFuture = oe4Var.M;
                    if (scheduledFuture != null) {
                        scheduledFuture.cancel(false);
                    }
                    oe4Var.M = null;
                    return;
                }
                oe4Var.I = true;
                ScheduledFuture scheduledFuture2 = oe4Var.M;
                if (scheduledFuture2 != null) {
                    scheduledFuture2.cancel(false);
                }
                oe4Var.M = null;
                oe4Var.M = oe4Var.w.schedule(new b24(oe4Var, (byte) 13), oe4.S, timeUnit);
                return;
            case 2:
                try {
                    oe4Var.x();
                    return;
                } catch (RuntimeException e) {
                    oe4Var.P = e;
                    v0e.e("ExtTexMgr", "Failed to remove texture frames", e);
                    CountDownLatch countDownLatch = oe4Var.N;
                    if (countDownLatch != null) {
                        countDownLatch.countDown();
                        return;
                    }
                    return;
                }
            case 3:
                nd3.c();
                if (oe4Var.L) {
                    ConcurrentLinkedQueue concurrentLinkedQueue = oe4Var.s;
                    kz4 kz4Var = oe4Var.K;
                    kz4Var.getClass();
                    concurrentLinkedQueue.add(kz4Var);
                }
                if (oe4Var.O) {
                    oe4Var.n.updateTexImage();
                    oe4Var.s.poll();
                    if (oe4Var.N != null && oe4Var.s.isEmpty()) {
                        oe4Var.N.countDown();
                        return;
                    }
                    return;
                }
                if (oe4Var.I) {
                    ScheduledFuture scheduledFuture3 = oe4Var.M;
                    if (scheduledFuture3 != null) {
                        scheduledFuture3.cancel(false);
                    }
                    oe4Var.M = null;
                    oe4Var.M = oe4Var.w.schedule(new b24(oe4Var, (byte) 13), oe4.S, timeUnit);
                }
                oe4Var.H++;
                oe4Var.w();
                return;
            case 4:
                oe4Var.J = null;
                if (oe4Var.I && oe4Var.s.isEmpty()) {
                    oe4Var.I = false;
                    lh3 lh3Var2 = oe4Var.e;
                    lh3Var2.getClass();
                    lh3Var2.b();
                    nd3.c();
                    ScheduledFuture scheduledFuture4 = oe4Var.M;
                    if (scheduledFuture4 != null) {
                        scheduledFuture4.cancel(false);
                    }
                    oe4Var.M = null;
                    return;
                }
                oe4Var.w();
                return;
            default:
                if (oe4Var.H != oe4Var.s.size()) {
                    int size = oe4Var.s.size();
                    int i = oe4Var.H;
                    Locale locale = Locale.US;
                    StringBuilder sb = new StringBuilder("Forcing EOS after missing ");
                    sb.append(size);
                    sb.append(" frames for ");
                    sb.append(oe4.S);
                    sb.append(" ms, with available frame count: ");
                    sb.append(i);
                    v0e.g("ExtTexMgr", sb.toString());
                    oe4Var.I = false;
                    oe4Var.J = null;
                    oe4Var.O = true;
                    oe4Var.x();
                    oe4Var.s.clear();
                    oe4Var.s();
                    return;
                }
                return;
        }
    }
}
