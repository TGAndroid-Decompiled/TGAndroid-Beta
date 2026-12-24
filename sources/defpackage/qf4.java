package defpackage;

import java.util.Locale;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
public final class qf4 implements z0d {
    public final byte a;
    public final sf4 b;

    public qf4(sf4 sf4Var, byte b) {
        this.a = b;
        this.b = sf4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        sf4 sf4Var = this.b;
        switch (b) {
            case 0:
                sf4Var.O = false;
                return;
            case 1:
                if (sf4Var.L) {
                    sf4Var.O = true;
                }
                if (sf4Var.s.isEmpty() && sf4Var.J == null) {
                    qi3 qi3Var = sf4Var.e;
                    qi3Var.getClass();
                    qi3Var.b();
                    re3.c();
                    ScheduledFuture scheduledFuture = sf4Var.M;
                    if (scheduledFuture != null) {
                        scheduledFuture.cancel(false);
                    }
                    sf4Var.M = null;
                    return;
                }
                sf4Var.I = true;
                ScheduledFuture scheduledFuture2 = sf4Var.M;
                if (scheduledFuture2 != null) {
                    scheduledFuture2.cancel(false);
                }
                sf4Var.M = null;
                sf4Var.M = sf4Var.w.schedule(new j24(sf4Var, (byte) 17), sf4.S, timeUnit);
                return;
            case 2:
                try {
                    sf4Var.w();
                    return;
                } catch (RuntimeException e) {
                    sf4Var.P = e;
                    j3e.e("ExtTexMgr", "Failed to remove texture frames", e);
                    CountDownLatch countDownLatch = sf4Var.N;
                    if (countDownLatch != null) {
                        countDownLatch.countDown();
                        return;
                    }
                    return;
                }
            case 3:
                re3.c();
                if (sf4Var.L) {
                    ConcurrentLinkedQueue concurrentLinkedQueue = sf4Var.s;
                    p05 p05Var = sf4Var.K;
                    p05Var.getClass();
                    concurrentLinkedQueue.add(p05Var);
                }
                if (sf4Var.O) {
                    sf4Var.n.updateTexImage();
                    sf4Var.s.poll();
                    if (sf4Var.N != null && sf4Var.s.isEmpty()) {
                        sf4Var.N.countDown();
                        return;
                    }
                    return;
                }
                if (sf4Var.I) {
                    ScheduledFuture scheduledFuture3 = sf4Var.M;
                    if (scheduledFuture3 != null) {
                        scheduledFuture3.cancel(false);
                    }
                    sf4Var.M = null;
                    sf4Var.M = sf4Var.w.schedule(new j24(sf4Var, (byte) 17), sf4.S, timeUnit);
                }
                sf4Var.H++;
                sf4Var.v();
                return;
            case 4:
                sf4Var.J = null;
                if (sf4Var.I && sf4Var.s.isEmpty()) {
                    sf4Var.I = false;
                    qi3 qi3Var2 = sf4Var.e;
                    qi3Var2.getClass();
                    qi3Var2.b();
                    re3.c();
                    ScheduledFuture scheduledFuture4 = sf4Var.M;
                    if (scheduledFuture4 != null) {
                        scheduledFuture4.cancel(false);
                    }
                    sf4Var.M = null;
                    return;
                }
                sf4Var.v();
                return;
            default:
                if (sf4Var.H != sf4Var.s.size()) {
                    int size = sf4Var.s.size();
                    int i = sf4Var.H;
                    Locale locale = Locale.US;
                    StringBuilder sb = new StringBuilder("Forcing EOS after missing ");
                    sb.append(size);
                    sb.append(" frames for ");
                    sb.append(sf4.S);
                    sb.append(" ms, with available frame count: ");
                    sb.append(i);
                    j3e.g("ExtTexMgr", sb.toString());
                    sf4Var.I = false;
                    sf4Var.J = null;
                    sf4Var.O = true;
                    sf4Var.w();
                    sf4Var.s.clear();
                    sf4Var.s();
                    return;
                }
                return;
        }
    }
}
