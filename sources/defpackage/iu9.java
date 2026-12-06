package defpackage;

import android.os.Handler;
public final class iu9 implements Runnable {
    public final byte a;
    public final qu9 b;
    public final tu9 c;

    public iu9(qu9 qu9Var, tu9 tu9Var, byte b) {
        this.a = b;
        this.b = qu9Var;
        this.c = tu9Var;
    }

    @Override
    public final void run() {
        zu9 zu9Var;
        switch (this.a) {
            case 0:
                qu9 qu9Var = this.b;
                tu9 tu9Var = this.c;
                qu9Var.getClass();
                iu9 iu9Var = new iu9(qu9Var, tu9Var, (byte) 3);
                Handler handler = qu9Var.n;
                if (handler != null) {
                    handler.post(iu9Var);
                    return;
                }
                return;
            case 1:
                qu9 qu9Var2 = this.b;
                tu9 tu9Var2 = this.c;
                qu9Var2.getClass();
                iu9 iu9Var2 = new iu9(qu9Var2, tu9Var2, (byte) 2);
                Handler handler2 = qu9Var2.n;
                if (handler2 != null) {
                    handler2.post(iu9Var2);
                    return;
                }
                return;
            case 2:
                qu9 qu9Var3 = this.b;
                tu9 tu9Var3 = this.c;
                if (qu9Var3.U && !qu9Var3.Y && qu9Var3.w == tu9Var3) {
                    qu9Var3.f();
                    if (qu9Var3.h0 == 0) {
                        qu9Var3.h0 = tu9Var3.e;
                    }
                    uu9 uu9Var = qu9Var3.j;
                    uu9Var.b("common A/V start completed: segmentElapsedMs=" + qu9.y(qu9Var3.E0));
                    jw9 jw9Var = (jw9) qu9Var3.k.b;
                    jw9Var.i.post(new uv9(jw9Var, (byte) 2));
                    return;
                }
                return;
            default:
                qu9 qu9Var4 = this.b;
                tu9 tu9Var4 = this.c;
                if (qu9Var4.U && !qu9Var4.Y && qu9Var4.w == tu9Var4 && qu9Var4.z != null && (zu9Var = qu9Var4.v) != null) {
                    try {
                        long j = tu9Var4.F;
                        if (j > 0) {
                            zu9Var.p = j;
                            zu9Var.Q = -1L;
                            zu9Var.R = 0L;
                            zu9Var.S = -1L;
                            zu9Var.q = Long.MAX_VALUE;
                            zu9Var.t0 = true;
                            uu9 uu9Var2 = qu9Var4.j;
                            uu9Var2.b("common A/V start armed; waiting for next camera frame: segmentElapsedMs=" + qu9.y(qu9Var4.E0));
                            return;
                        }
                        throw new IllegalArgumentException("Invalid recording time origin");
                    } catch (RuntimeException e) {
                        qu9Var4.f();
                        qu9Var4.N(e);
                        return;
                    }
                }
                return;
        }
    }
}
