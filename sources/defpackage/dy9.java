package defpackage;

import android.os.Handler;
public final class dy9 implements Runnable {
    public final byte a;
    public final ky9 b;
    public final ny9 c;

    public dy9(ky9 ky9Var, ny9 ny9Var, byte b) {
        this.a = b;
        this.b = ky9Var;
        this.c = ny9Var;
    }

    @Override
    public final void run() {
        ty9 ty9Var;
        switch (this.a) {
            case 0:
                ky9 ky9Var = this.b;
                ny9 ny9Var = this.c;
                ky9Var.getClass();
                dy9 dy9Var = new dy9(ky9Var, ny9Var, (byte) 3);
                Handler handler = ky9Var.n;
                if (handler != null) {
                    handler.post(dy9Var);
                    return;
                }
                return;
            case 1:
                ky9 ky9Var2 = this.b;
                ny9 ny9Var2 = this.c;
                ky9Var2.getClass();
                dy9 dy9Var2 = new dy9(ky9Var2, ny9Var2, (byte) 2);
                Handler handler2 = ky9Var2.n;
                if (handler2 != null) {
                    handler2.post(dy9Var2);
                    return;
                }
                return;
            case 2:
                ky9 ky9Var3 = this.b;
                ny9 ny9Var3 = this.c;
                if (ky9Var3.U && !ky9Var3.Y && ky9Var3.w == ny9Var3) {
                    ky9Var3.f();
                    if (ky9Var3.h0 == 0) {
                        ky9Var3.h0 = ny9Var3.e;
                    }
                    oy9 oy9Var = ky9Var3.j;
                    oy9Var.b("common A/V start completed: segmentElapsedMs=" + ky9.y(ky9Var3.E0));
                    c0a c0aVar = (c0a) ky9Var3.k.b;
                    c0aVar.i.post(new oz9(c0aVar, (byte) 2));
                    return;
                }
                return;
            default:
                ky9 ky9Var4 = this.b;
                ny9 ny9Var4 = this.c;
                if (ky9Var4.U && !ky9Var4.Y && ky9Var4.w == ny9Var4 && ky9Var4.z != null && (ty9Var = ky9Var4.v) != null) {
                    try {
                        long j = ny9Var4.F;
                        if (j > 0) {
                            ty9Var.p = j;
                            ty9Var.Q = -1L;
                            ty9Var.R = 0L;
                            ty9Var.S = -1L;
                            ty9Var.q = Long.MAX_VALUE;
                            ty9Var.t0 = true;
                            oy9 oy9Var2 = ky9Var4.j;
                            oy9Var2.b("common A/V start armed; waiting for next camera frame: segmentElapsedMs=" + ky9.y(ky9Var4.E0));
                            return;
                        }
                        throw new IllegalArgumentException("Invalid recording time origin");
                    } catch (RuntimeException e) {
                        ky9Var4.f();
                        ky9Var4.N(e);
                        return;
                    }
                }
                return;
        }
    }
}
