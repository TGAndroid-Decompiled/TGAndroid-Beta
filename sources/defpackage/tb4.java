package defpackage;

import java.util.Locale;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
public final class tb4 implements paf {
    public final byte a;
    public final vb4 b;

    public tb4(vb4 vb4Var, byte b) {
        this.a = b;
        this.b = vb4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        vb4 vb4Var = this.b;
        switch (b) {
            case 0:
                vb4Var.O = false;
                return;
            case 1:
                if (vb4Var.L) {
                    vb4Var.O = true;
                }
                if (vb4Var.s.isEmpty() && vb4Var.J == null) {
                    mf3 mf3Var = vb4Var.e;
                    mf3Var.getClass();
                    mf3Var.b();
                    mb3.c();
                    ScheduledFuture scheduledFuture = vb4Var.M;
                    if (scheduledFuture != null) {
                        scheduledFuture.cancel(false);
                    }
                    vb4Var.M = null;
                    return;
                }
                vb4Var.I = true;
                ScheduledFuture scheduledFuture2 = vb4Var.M;
                if (scheduledFuture2 != null) {
                    scheduledFuture2.cancel(false);
                }
                vb4Var.M = null;
                vb4Var.M = vb4Var.w.schedule(new wy3(vb4Var, (byte) 18), vb4.S, timeUnit);
                return;
            case 2:
                try {
                    vb4Var.w();
                    return;
                } catch (RuntimeException e) {
                    vb4Var.P = e;
                    cdg.e("ExtTexMgr", "Failed to remove texture frames", e);
                    CountDownLatch countDownLatch = vb4Var.N;
                    if (countDownLatch != null) {
                        countDownLatch.countDown();
                        return;
                    }
                    return;
                }
            case 3:
                mb3.c();
                if (vb4Var.L) {
                    ConcurrentLinkedQueue concurrentLinkedQueue = vb4Var.s;
                    jw4 jw4Var = vb4Var.K;
                    jw4Var.getClass();
                    concurrentLinkedQueue.add(jw4Var);
                }
                if (vb4Var.O) {
                    vb4Var.n.updateTexImage();
                    vb4Var.s.poll();
                    if (vb4Var.N != null && vb4Var.s.isEmpty()) {
                        vb4Var.N.countDown();
                        return;
                    }
                    return;
                }
                if (vb4Var.I) {
                    ScheduledFuture scheduledFuture3 = vb4Var.M;
                    if (scheduledFuture3 != null) {
                        scheduledFuture3.cancel(false);
                    }
                    vb4Var.M = null;
                    vb4Var.M = vb4Var.w.schedule(new wy3(vb4Var, (byte) 18), vb4.S, timeUnit);
                }
                vb4Var.H++;
                vb4Var.v();
                return;
            case 4:
                vb4Var.J = null;
                if (vb4Var.I && vb4Var.s.isEmpty()) {
                    vb4Var.I = false;
                    mf3 mf3Var2 = vb4Var.e;
                    mf3Var2.getClass();
                    mf3Var2.b();
                    mb3.c();
                    ScheduledFuture scheduledFuture4 = vb4Var.M;
                    if (scheduledFuture4 != null) {
                        scheduledFuture4.cancel(false);
                    }
                    vb4Var.M = null;
                    return;
                }
                vb4Var.v();
                return;
            default:
                if (vb4Var.H != vb4Var.s.size()) {
                    int size = vb4Var.s.size();
                    int i = vb4Var.H;
                    Locale locale = Locale.US;
                    StringBuilder sb = new StringBuilder("Forcing EOS after missing ");
                    sb.append(size);
                    sb.append(" frames for ");
                    sb.append(vb4.S);
                    sb.append(" ms, with available frame count: ");
                    sb.append(i);
                    cdg.g("ExtTexMgr", sb.toString());
                    vb4Var.I = false;
                    vb4Var.J = null;
                    vb4Var.O = true;
                    vb4Var.w();
                    vb4Var.s.clear();
                    vb4Var.s();
                    return;
                }
                return;
        }
    }
}
