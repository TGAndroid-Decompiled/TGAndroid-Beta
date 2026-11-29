package defpackage;

import android.os.Handler;
public final class aq9 implements Runnable {
    public final byte a;
    public final iq9 b;
    public final lq9 c;

    public aq9(iq9 iq9Var, lq9 lq9Var, byte b) {
        this.a = b;
        this.b = iq9Var;
        this.c = lq9Var;
    }

    @Override
    public final void run() {
        rq9 rq9Var;
        switch (this.a) {
            case 0:
                iq9 iq9Var = this.b;
                aq9 aq9Var = new aq9(iq9Var, this.c, (byte) 3);
                Handler handler = iq9Var.n;
                if (handler != null) {
                    handler.post(aq9Var);
                    return;
                }
                return;
            case 1:
                iq9 iq9Var2 = this.b;
                aq9 aq9Var2 = new aq9(iq9Var2, this.c, (byte) 2);
                Handler handler2 = iq9Var2.n;
                if (handler2 != null) {
                    handler2.post(aq9Var2);
                    return;
                }
                return;
            case 2:
                iq9 iq9Var3 = this.b;
                lq9 lq9Var = this.c;
                if (iq9Var3.U && !iq9Var3.Y && iq9Var3.w == lq9Var) {
                    iq9Var3.f();
                    if (iq9Var3.f0 == 0) {
                        iq9Var3.f0 = lq9Var.e;
                    }
                    mq9 mq9Var = iq9Var3.j;
                    mq9Var.b("common A/V start completed: segmentElapsedMs=" + iq9.x(iq9Var3.C0));
                    bs9 bs9Var = (bs9) iq9Var3.k.b;
                    bs9Var.i.post(new mr9(bs9Var, (byte) 2));
                    return;
                }
                return;
            default:
                iq9 iq9Var4 = this.b;
                lq9 lq9Var2 = this.c;
                if (iq9Var4.U && !iq9Var4.Y && iq9Var4.w == lq9Var2 && iq9Var4.z != null && (rq9Var = iq9Var4.v) != null) {
                    try {
                        long j = lq9Var2.F;
                        if (j > 0) {
                            rq9Var.p = j;
                            rq9Var.Q = -1L;
                            rq9Var.R = 0L;
                            rq9Var.S = -1L;
                            rq9Var.q = Long.MAX_VALUE;
                            rq9Var.t0 = true;
                            mq9 mq9Var2 = iq9Var4.j;
                            mq9Var2.b("common A/V start armed; waiting for next camera frame: segmentElapsedMs=" + iq9.x(iq9Var4.C0));
                            return;
                        }
                        throw new IllegalArgumentException("Invalid recording time origin");
                    } catch (RuntimeException e) {
                        iq9Var4.f();
                        iq9Var4.M(e);
                        return;
                    }
                }
                return;
        }
    }
}
