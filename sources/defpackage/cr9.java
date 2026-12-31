package defpackage;

import android.os.Handler;
public final class cr9 implements Runnable {
    public final byte a;
    public final jr9 b;
    public final lr9 c;

    public cr9(jr9 jr9Var, lr9 lr9Var, byte b) {
        this.a = b;
        this.b = jr9Var;
        this.c = lr9Var;
    }

    @Override
    public final void run() {
        zr9 zr9Var;
        switch (this.a) {
            case 0:
                jr9 jr9Var = this.b;
                lr9 lr9Var = this.c;
                jr9Var.getClass();
                cr9 cr9Var = new cr9(jr9Var, lr9Var, (byte) 3);
                Handler handler = jr9Var.n;
                if (handler != null) {
                    handler.post(cr9Var);
                    return;
                }
                return;
            case 1:
                jr9 jr9Var2 = this.b;
                lr9 lr9Var2 = this.c;
                jr9Var2.getClass();
                cr9 cr9Var2 = new cr9(jr9Var2, lr9Var2, (byte) 2);
                Handler handler2 = jr9Var2.n;
                if (handler2 != null) {
                    handler2.post(cr9Var2);
                    return;
                }
                return;
            case 2:
                jr9 jr9Var3 = this.b;
                lr9 lr9Var3 = this.c;
                if (jr9Var3.V && !jr9Var3.Z && jr9Var3.w == lr9Var3) {
                    jr9Var3.f();
                    if (jr9Var3.i0 == 0) {
                        jr9Var3.i0 = lr9Var3.f;
                    }
                    mr9 mr9Var = jr9Var3.j;
                    mr9Var.b("common A/V start completed: segmentElapsedMs=" + jr9.y(jr9Var3.G0));
                    kt9 kt9Var = (kt9) jr9Var3.k.b;
                    kt9Var.i.post(new vs9(kt9Var, (byte) 2));
                    return;
                }
                return;
            default:
                jr9 jr9Var4 = this.b;
                lr9 lr9Var4 = this.c;
                if (jr9Var4.V && !jr9Var4.Z && jr9Var4.w == lr9Var4 && jr9Var4.z != null && (zr9Var = jr9Var4.v) != null) {
                    try {
                        long j = lr9Var4.G;
                        if (j > 0) {
                            zr9Var.z = j;
                            zr9Var.t0 = -1L;
                            zr9Var.u0 = 0L;
                            zr9Var.v0 = -1L;
                            zr9Var.A = Long.MAX_VALUE;
                            zr9Var.Y0 = true;
                            mr9 mr9Var2 = jr9Var4.j;
                            mr9Var2.b("common A/V start armed; waiting for next camera frame: segmentElapsedMs=" + jr9.y(jr9Var4.G0));
                            return;
                        }
                        throw new IllegalArgumentException("Invalid recording time origin");
                    } catch (RuntimeException e) {
                        jr9Var4.f();
                        jr9Var4.R(e);
                        return;
                    }
                }
                return;
        }
    }
}
