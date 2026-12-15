package defpackage;

import android.os.Handler;
public final class fw9 implements Runnable {
    public final byte a;
    public final mw9 b;
    public final pw9 c;

    public fw9(mw9 mw9Var, pw9 pw9Var, byte b) {
        this.a = b;
        this.b = mw9Var;
        this.c = pw9Var;
    }

    @Override
    public final void run() {
        vw9 vw9Var;
        switch (this.a) {
            case 0:
                mw9 mw9Var = this.b;
                pw9 pw9Var = this.c;
                mw9Var.getClass();
                fw9 fw9Var = new fw9(mw9Var, pw9Var, (byte) 3);
                Handler handler = mw9Var.n;
                if (handler != null) {
                    handler.post(fw9Var);
                    return;
                }
                return;
            case 1:
                mw9 mw9Var2 = this.b;
                pw9 pw9Var2 = this.c;
                mw9Var2.getClass();
                fw9 fw9Var2 = new fw9(mw9Var2, pw9Var2, (byte) 2);
                Handler handler2 = mw9Var2.n;
                if (handler2 != null) {
                    handler2.post(fw9Var2);
                    return;
                }
                return;
            case 2:
                mw9 mw9Var3 = this.b;
                pw9 pw9Var3 = this.c;
                if (mw9Var3.U && !mw9Var3.Y && mw9Var3.w == pw9Var3) {
                    mw9Var3.f();
                    if (mw9Var3.h0 == 0) {
                        mw9Var3.h0 = pw9Var3.e;
                    }
                    qw9 qw9Var = mw9Var3.j;
                    qw9Var.b("common A/V start completed: segmentElapsedMs=" + mw9.y(mw9Var3.E0));
                    fy9 fy9Var = (fy9) mw9Var3.k.b;
                    fy9Var.i.post(new qx9(fy9Var, (byte) 2));
                    return;
                }
                return;
            default:
                mw9 mw9Var4 = this.b;
                pw9 pw9Var4 = this.c;
                if (mw9Var4.U && !mw9Var4.Y && mw9Var4.w == pw9Var4 && mw9Var4.z != null && (vw9Var = mw9Var4.v) != null) {
                    try {
                        long j = pw9Var4.F;
                        if (j > 0) {
                            vw9Var.p = j;
                            vw9Var.Q = -1L;
                            vw9Var.R = 0L;
                            vw9Var.S = -1L;
                            vw9Var.q = Long.MAX_VALUE;
                            vw9Var.t0 = true;
                            qw9 qw9Var2 = mw9Var4.j;
                            qw9Var2.b("common A/V start armed; waiting for next camera frame: segmentElapsedMs=" + mw9.y(mw9Var4.E0));
                            return;
                        }
                        throw new IllegalArgumentException("Invalid recording time origin");
                    } catch (RuntimeException e) {
                        mw9Var4.f();
                        mw9Var4.N(e);
                        return;
                    }
                }
                return;
        }
    }
}
