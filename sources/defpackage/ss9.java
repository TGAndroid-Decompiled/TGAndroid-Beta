package defpackage;

import android.os.Handler;
public final class ss9 implements Runnable {
    public final byte a;
    public final at9 b;
    public final dt9 c;

    public ss9(at9 at9Var, dt9 dt9Var, byte b) {
        this.a = b;
        this.b = at9Var;
        this.c = dt9Var;
    }

    @Override
    public final void run() {
        jt9 jt9Var;
        switch (this.a) {
            case 0:
                at9 at9Var = this.b;
                ss9 ss9Var = new ss9(at9Var, this.c, (byte) 3);
                Handler handler = at9Var.n;
                if (handler != null) {
                    handler.post(ss9Var);
                    return;
                }
                return;
            case 1:
                at9 at9Var2 = this.b;
                ss9 ss9Var2 = new ss9(at9Var2, this.c, (byte) 2);
                Handler handler2 = at9Var2.n;
                if (handler2 != null) {
                    handler2.post(ss9Var2);
                    return;
                }
                return;
            case 2:
                at9 at9Var3 = this.b;
                dt9 dt9Var = this.c;
                if (at9Var3.U && !at9Var3.Y && at9Var3.w == dt9Var) {
                    at9Var3.f();
                    if (at9Var3.f0 == 0) {
                        at9Var3.f0 = dt9Var.e;
                    }
                    et9 et9Var = at9Var3.j;
                    et9Var.b("common A/V start completed: segmentElapsedMs=" + at9.x(at9Var3.C0));
                    tu9 tu9Var = (tu9) at9Var3.k.b;
                    tu9Var.i.post(new eu9(tu9Var, (byte) 2));
                    return;
                }
                return;
            default:
                at9 at9Var4 = this.b;
                dt9 dt9Var2 = this.c;
                if (at9Var4.U && !at9Var4.Y && at9Var4.w == dt9Var2 && at9Var4.z != null && (jt9Var = at9Var4.v) != null) {
                    try {
                        long j = dt9Var2.F;
                        if (j > 0) {
                            jt9Var.p = j;
                            jt9Var.Q = -1L;
                            jt9Var.R = 0L;
                            jt9Var.S = -1L;
                            jt9Var.q = Long.MAX_VALUE;
                            jt9Var.t0 = true;
                            et9 et9Var2 = at9Var4.j;
                            et9Var2.b("common A/V start armed; waiting for next camera frame: segmentElapsedMs=" + at9.x(at9Var4.C0));
                            return;
                        }
                        throw new IllegalArgumentException("Invalid recording time origin");
                    } catch (RuntimeException e) {
                        at9Var4.f();
                        at9Var4.M(e);
                        return;
                    }
                }
                return;
        }
    }
}
