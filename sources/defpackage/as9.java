package defpackage;

import android.os.Handler;
public final class as9 implements Runnable {
    public final byte a;
    public final is9 b;
    public final ls9 c;

    public as9(is9 is9Var, ls9 ls9Var, byte b) {
        this.a = b;
        this.b = is9Var;
        this.c = ls9Var;
    }

    @Override
    public final void run() {
        ss9 ss9Var;
        switch (this.a) {
            case 0:
                is9 is9Var = this.b;
                as9 as9Var = new as9(is9Var, this.c, (byte) 3);
                Handler handler = is9Var.n;
                if (handler != null) {
                    handler.post(as9Var);
                    return;
                }
                return;
            case 1:
                is9 is9Var2 = this.b;
                as9 as9Var2 = new as9(is9Var2, this.c, (byte) 2);
                Handler handler2 = is9Var2.n;
                if (handler2 != null) {
                    handler2.post(as9Var2);
                    return;
                }
                return;
            case 2:
                is9 is9Var3 = this.b;
                ls9 ls9Var = this.c;
                if (is9Var3.U && !is9Var3.Y && is9Var3.w == ls9Var) {
                    is9Var3.f();
                    if (is9Var3.f0 == 0) {
                        is9Var3.f0 = ls9Var.e;
                    }
                    ms9 ms9Var = is9Var3.j;
                    ms9Var.b("common A/V start completed: segmentElapsedMs=" + is9.x(is9Var3.C0));
                    cu9 cu9Var = (cu9) is9Var3.k.b;
                    cu9Var.i.post(new nt9(cu9Var, (byte) 2));
                    return;
                }
                return;
            default:
                is9 is9Var4 = this.b;
                ls9 ls9Var2 = this.c;
                if (is9Var4.U && !is9Var4.Y && is9Var4.w == ls9Var2 && is9Var4.z != null && (ss9Var = is9Var4.v) != null) {
                    try {
                        long j = ls9Var2.F;
                        if (j > 0) {
                            ss9Var.p = j;
                            ss9Var.Q = -1L;
                            ss9Var.R = 0L;
                            ss9Var.S = -1L;
                            ss9Var.q = Long.MAX_VALUE;
                            ss9Var.t0 = true;
                            ms9 ms9Var2 = is9Var4.j;
                            ms9Var2.b("common A/V start armed; waiting for next camera frame: segmentElapsedMs=" + is9.x(is9Var4.C0));
                            return;
                        }
                        throw new IllegalArgumentException("Invalid recording time origin");
                    } catch (RuntimeException e) {
                        is9Var4.f();
                        is9Var4.M(e);
                        return;
                    }
                }
                return;
        }
    }
}
