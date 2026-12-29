package defpackage;

import java.util.Locale;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
public final class ub4 implements lef {
    public final byte a;
    public final wb4 b;

    public ub4(wb4 wb4Var, byte b) {
        this.a = b;
        this.b = wb4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        wb4 wb4Var = this.b;
        switch (b) {
            case 0:
                wb4Var.O = false;
                return;
            case 1:
                if (wb4Var.L) {
                    wb4Var.O = true;
                }
                if (wb4Var.s.isEmpty() && wb4Var.J == null) {
                    nf3 nf3Var = wb4Var.e;
                    nf3Var.getClass();
                    nf3Var.b();
                    nb3.c();
                    ScheduledFuture scheduledFuture = wb4Var.M;
                    if (scheduledFuture != null) {
                        scheduledFuture.cancel(false);
                    }
                    wb4Var.M = null;
                    return;
                }
                wb4Var.I = true;
                ScheduledFuture scheduledFuture2 = wb4Var.M;
                if (scheduledFuture2 != null) {
                    scheduledFuture2.cancel(false);
                }
                wb4Var.M = null;
                wb4Var.M = wb4Var.w.schedule(new xy3(wb4Var, (byte) 18), wb4.S, timeUnit);
                return;
            case 2:
                try {
                    wb4Var.w();
                    return;
                } catch (RuntimeException e) {
                    wb4Var.P = e;
                    tgg.e("ExtTexMgr", "Failed to remove texture frames", e);
                    CountDownLatch countDownLatch = wb4Var.N;
                    if (countDownLatch != null) {
                        countDownLatch.countDown();
                        return;
                    }
                    return;
                }
            case 3:
                nb3.c();
                if (wb4Var.L) {
                    ConcurrentLinkedQueue concurrentLinkedQueue = wb4Var.s;
                    kw4 kw4Var = wb4Var.K;
                    kw4Var.getClass();
                    concurrentLinkedQueue.add(kw4Var);
                }
                if (wb4Var.O) {
                    wb4Var.n.updateTexImage();
                    wb4Var.s.poll();
                    if (wb4Var.N != null && wb4Var.s.isEmpty()) {
                        wb4Var.N.countDown();
                        return;
                    }
                    return;
                }
                if (wb4Var.I) {
                    ScheduledFuture scheduledFuture3 = wb4Var.M;
                    if (scheduledFuture3 != null) {
                        scheduledFuture3.cancel(false);
                    }
                    wb4Var.M = null;
                    wb4Var.M = wb4Var.w.schedule(new xy3(wb4Var, (byte) 18), wb4.S, timeUnit);
                }
                wb4Var.H++;
                wb4Var.v();
                return;
            case 4:
                wb4Var.J = null;
                if (wb4Var.I && wb4Var.s.isEmpty()) {
                    wb4Var.I = false;
                    nf3 nf3Var2 = wb4Var.e;
                    nf3Var2.getClass();
                    nf3Var2.b();
                    nb3.c();
                    ScheduledFuture scheduledFuture4 = wb4Var.M;
                    if (scheduledFuture4 != null) {
                        scheduledFuture4.cancel(false);
                    }
                    wb4Var.M = null;
                    return;
                }
                wb4Var.v();
                return;
            default:
                if (wb4Var.H != wb4Var.s.size()) {
                    int size = wb4Var.s.size();
                    int i = wb4Var.H;
                    Locale locale = Locale.US;
                    StringBuilder sb = new StringBuilder("Forcing EOS after missing ");
                    sb.append(size);
                    sb.append(" frames for ");
                    sb.append(wb4.S);
                    sb.append(" ms, with available frame count: ");
                    sb.append(i);
                    tgg.g("ExtTexMgr", sb.toString());
                    wb4Var.I = false;
                    wb4Var.J = null;
                    wb4Var.O = true;
                    wb4Var.w();
                    wb4Var.s.clear();
                    wb4Var.s();
                    return;
                }
                return;
        }
    }
}
