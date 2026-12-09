package defpackage;

import android.os.Handler;
public final class ev9 implements Runnable {
    public final byte a;
    public final mv9 b;
    public final pv9 c;

    public ev9(mv9 mv9Var, pv9 pv9Var, byte b) {
        this.a = b;
        this.b = mv9Var;
        this.c = pv9Var;
    }

    @Override
    public final void run() {
        vv9 vv9Var;
        switch (this.a) {
            case 0:
                mv9 mv9Var = this.b;
                pv9 pv9Var = this.c;
                mv9Var.getClass();
                ev9 ev9Var = new ev9(mv9Var, pv9Var, (byte) 3);
                Handler handler = mv9Var.n;
                if (handler != null) {
                    handler.post(ev9Var);
                    return;
                }
                return;
            case 1:
                mv9 mv9Var2 = this.b;
                pv9 pv9Var2 = this.c;
                mv9Var2.getClass();
                ev9 ev9Var2 = new ev9(mv9Var2, pv9Var2, (byte) 2);
                Handler handler2 = mv9Var2.n;
                if (handler2 != null) {
                    handler2.post(ev9Var2);
                    return;
                }
                return;
            case 2:
                mv9 mv9Var3 = this.b;
                pv9 pv9Var3 = this.c;
                if (mv9Var3.U && !mv9Var3.Y && mv9Var3.w == pv9Var3) {
                    mv9Var3.f();
                    if (mv9Var3.h0 == 0) {
                        mv9Var3.h0 = pv9Var3.e;
                    }
                    qv9 qv9Var = mv9Var3.j;
                    qv9Var.b("common A/V start completed: segmentElapsedMs=" + mv9.y(mv9Var3.E0));
                    fx9 fx9Var = (fx9) mv9Var3.k.b;
                    fx9Var.i.post(new qw9(fx9Var, (byte) 2));
                    return;
                }
                return;
            default:
                mv9 mv9Var4 = this.b;
                pv9 pv9Var4 = this.c;
                if (mv9Var4.U && !mv9Var4.Y && mv9Var4.w == pv9Var4 && mv9Var4.z != null && (vv9Var = mv9Var4.v) != null) {
                    try {
                        long j = pv9Var4.F;
                        if (j > 0) {
                            vv9Var.p = j;
                            vv9Var.Q = -1L;
                            vv9Var.R = 0L;
                            vv9Var.S = -1L;
                            vv9Var.q = Long.MAX_VALUE;
                            vv9Var.t0 = true;
                            qv9 qv9Var2 = mv9Var4.j;
                            qv9Var2.b("common A/V start armed; waiting for next camera frame: segmentElapsedMs=" + mv9.y(mv9Var4.E0));
                            return;
                        }
                        throw new IllegalArgumentException("Invalid recording time origin");
                    } catch (RuntimeException e) {
                        mv9Var4.f();
                        mv9Var4.N(e);
                        return;
                    }
                }
                return;
        }
    }
}
