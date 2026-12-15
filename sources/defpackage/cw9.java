package defpackage;

import android.os.Handler;
public final class cw9 implements Runnable {
    public final byte a;
    public final jw9 b;
    public final mw9 c;

    public cw9(jw9 jw9Var, mw9 mw9Var, byte b) {
        this.a = b;
        this.b = jw9Var;
        this.c = mw9Var;
    }

    @Override
    public final void run() {
        sw9 sw9Var;
        switch (this.a) {
            case 0:
                jw9 jw9Var = this.b;
                mw9 mw9Var = this.c;
                jw9Var.getClass();
                cw9 cw9Var = new cw9(jw9Var, mw9Var, (byte) 3);
                Handler handler = jw9Var.n;
                if (handler != null) {
                    handler.post(cw9Var);
                    return;
                }
                return;
            case 1:
                jw9 jw9Var2 = this.b;
                mw9 mw9Var2 = this.c;
                jw9Var2.getClass();
                cw9 cw9Var2 = new cw9(jw9Var2, mw9Var2, (byte) 2);
                Handler handler2 = jw9Var2.n;
                if (handler2 != null) {
                    handler2.post(cw9Var2);
                    return;
                }
                return;
            case 2:
                jw9 jw9Var3 = this.b;
                mw9 mw9Var3 = this.c;
                if (jw9Var3.U && !jw9Var3.Y && jw9Var3.w == mw9Var3) {
                    jw9Var3.f();
                    if (jw9Var3.h0 == 0) {
                        jw9Var3.h0 = mw9Var3.e;
                    }
                    nw9 nw9Var = jw9Var3.j;
                    nw9Var.b("common A/V start completed: segmentElapsedMs=" + jw9.y(jw9Var3.E0));
                    cy9 cy9Var = (cy9) jw9Var3.k.b;
                    cy9Var.i.post(new nx9(cy9Var, (byte) 2));
                    return;
                }
                return;
            default:
                jw9 jw9Var4 = this.b;
                mw9 mw9Var4 = this.c;
                if (jw9Var4.U && !jw9Var4.Y && jw9Var4.w == mw9Var4 && jw9Var4.z != null && (sw9Var = jw9Var4.v) != null) {
                    try {
                        long j = mw9Var4.F;
                        if (j > 0) {
                            sw9Var.p = j;
                            sw9Var.Q = -1L;
                            sw9Var.R = 0L;
                            sw9Var.S = -1L;
                            sw9Var.q = Long.MAX_VALUE;
                            sw9Var.t0 = true;
                            nw9 nw9Var2 = jw9Var4.j;
                            nw9Var2.b("common A/V start armed; waiting for next camera frame: segmentElapsedMs=" + jw9.y(jw9Var4.E0));
                            return;
                        }
                        throw new IllegalArgumentException("Invalid recording time origin");
                    } catch (RuntimeException e) {
                        jw9Var4.f();
                        jw9Var4.N(e);
                        return;
                    }
                }
                return;
        }
    }
}
