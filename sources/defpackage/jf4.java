package defpackage;

import java.util.Locale;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
public final class jf4 implements eke {
    public final byte a;
    public final lf4 b;

    public jf4(lf4 lf4Var, byte b) {
        this.a = b;
        this.b = lf4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        lf4 lf4Var = this.b;
        switch (b) {
            case 0:
                lf4Var.O = false;
                return;
            case 1:
                if (lf4Var.L) {
                    lf4Var.O = true;
                }
                if (lf4Var.s.isEmpty() && lf4Var.J == null) {
                    hi3 hi3Var = lf4Var.e;
                    hi3Var.getClass();
                    hi3Var.b();
                    je3.c();
                    ScheduledFuture scheduledFuture = lf4Var.M;
                    if (scheduledFuture != null) {
                        scheduledFuture.cancel(false);
                    }
                    lf4Var.M = null;
                    return;
                }
                lf4Var.I = true;
                ScheduledFuture scheduledFuture2 = lf4Var.M;
                if (scheduledFuture2 != null) {
                    scheduledFuture2.cancel(false);
                }
                lf4Var.M = null;
                lf4Var.M = lf4Var.w.schedule(new g24(lf4Var, (byte) 16), lf4.S, timeUnit);
                return;
            case 2:
                try {
                    lf4Var.w();
                    return;
                } catch (RuntimeException e) {
                    lf4Var.P = e;
                    rmf.e("ExtTexMgr", "Failed to remove texture frames", e);
                    CountDownLatch countDownLatch = lf4Var.N;
                    if (countDownLatch != null) {
                        countDownLatch.countDown();
                        return;
                    }
                    return;
                }
            case 3:
                je3.c();
                if (lf4Var.L) {
                    ConcurrentLinkedQueue concurrentLinkedQueue = lf4Var.s;
                    j05 j05Var = lf4Var.K;
                    j05Var.getClass();
                    concurrentLinkedQueue.add(j05Var);
                }
                if (lf4Var.O) {
                    lf4Var.n.updateTexImage();
                    lf4Var.s.poll();
                    if (lf4Var.N != null && lf4Var.s.isEmpty()) {
                        lf4Var.N.countDown();
                        return;
                    }
                    return;
                }
                if (lf4Var.I) {
                    ScheduledFuture scheduledFuture3 = lf4Var.M;
                    if (scheduledFuture3 != null) {
                        scheduledFuture3.cancel(false);
                    }
                    lf4Var.M = null;
                    lf4Var.M = lf4Var.w.schedule(new g24(lf4Var, (byte) 16), lf4.S, timeUnit);
                }
                lf4Var.H++;
                lf4Var.v();
                return;
            case 4:
                lf4Var.J = null;
                if (lf4Var.I && lf4Var.s.isEmpty()) {
                    lf4Var.I = false;
                    hi3 hi3Var2 = lf4Var.e;
                    hi3Var2.getClass();
                    hi3Var2.b();
                    je3.c();
                    ScheduledFuture scheduledFuture4 = lf4Var.M;
                    if (scheduledFuture4 != null) {
                        scheduledFuture4.cancel(false);
                    }
                    lf4Var.M = null;
                    return;
                }
                lf4Var.v();
                return;
            default:
                if (lf4Var.H != lf4Var.s.size()) {
                    int size = lf4Var.s.size();
                    int i = lf4Var.H;
                    Locale locale = Locale.US;
                    StringBuilder sb = new StringBuilder("Forcing EOS after missing ");
                    sb.append(size);
                    sb.append(" frames for ");
                    sb.append(lf4.S);
                    sb.append(" ms, with available frame count: ");
                    sb.append(i);
                    rmf.g("ExtTexMgr", sb.toString());
                    lf4Var.I = false;
                    lf4Var.J = null;
                    lf4Var.O = true;
                    lf4Var.w();
                    lf4Var.s.clear();
                    lf4Var.s();
                    return;
                }
                return;
        }
    }
}
