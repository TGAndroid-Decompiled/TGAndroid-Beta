package defpackage;

import android.os.Handler;
public final class bx9 implements Runnable {
    public final byte a;
    public final ix9 b;
    public final kx9 c;

    public bx9(ix9 ix9Var, kx9 kx9Var, byte b) {
        this.a = b;
        this.b = ix9Var;
        this.c = kx9Var;
    }

    @Override
    public final void run() {
        yx9 yx9Var;
        switch (this.a) {
            case 0:
                ix9 ix9Var = this.b;
                kx9 kx9Var = this.c;
                ix9Var.getClass();
                bx9 bx9Var = new bx9(ix9Var, kx9Var, (byte) 3);
                Handler handler = ix9Var.n;
                if (handler != null) {
                    handler.post(bx9Var);
                    return;
                }
                return;
            case 1:
                ix9 ix9Var2 = this.b;
                kx9 kx9Var2 = this.c;
                ix9Var2.getClass();
                bx9 bx9Var2 = new bx9(ix9Var2, kx9Var2, (byte) 2);
                Handler handler2 = ix9Var2.n;
                if (handler2 != null) {
                    handler2.post(bx9Var2);
                    return;
                }
                return;
            case 2:
                ix9 ix9Var3 = this.b;
                kx9 kx9Var3 = this.c;
                if (ix9Var3.V && !ix9Var3.Z && ix9Var3.w == kx9Var3) {
                    ix9Var3.f();
                    if (ix9Var3.i0 == 0) {
                        ix9Var3.i0 = kx9Var3.f;
                    }
                    lx9 lx9Var = ix9Var3.j;
                    lx9Var.b("common A/V start completed: segmentElapsedMs=" + ix9.y(ix9Var3.G0));
                    iz9 iz9Var = (iz9) ix9Var3.k.b;
                    iz9Var.i.post(new uy9(iz9Var, (byte) 2));
                    return;
                }
                return;
            default:
                ix9 ix9Var4 = this.b;
                kx9 kx9Var4 = this.c;
                if (ix9Var4.V && !ix9Var4.Z && ix9Var4.w == kx9Var4 && ix9Var4.z != null && (yx9Var = ix9Var4.v) != null) {
                    try {
                        long j = kx9Var4.G;
                        if (j > 0) {
                            yx9Var.z = j;
                            yx9Var.t0 = -1L;
                            yx9Var.u0 = 0L;
                            yx9Var.v0 = -1L;
                            yx9Var.A = Long.MAX_VALUE;
                            yx9Var.Y0 = true;
                            lx9 lx9Var2 = ix9Var4.j;
                            lx9Var2.b("common A/V start armed; waiting for next camera frame: segmentElapsedMs=" + ix9.y(ix9Var4.G0));
                            return;
                        }
                        throw new IllegalArgumentException("Invalid recording time origin");
                    } catch (RuntimeException e) {
                        ix9Var4.f();
                        ix9Var4.R(e);
                        return;
                    }
                }
                return;
        }
    }
}
