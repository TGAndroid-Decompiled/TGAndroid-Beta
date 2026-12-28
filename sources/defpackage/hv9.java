package defpackage;

import android.os.Handler;
public final class hv9 implements Runnable {
    public final byte a;
    public final ov9 b;
    public final qv9 c;

    public hv9(ov9 ov9Var, qv9 qv9Var, byte b) {
        this.a = b;
        this.b = ov9Var;
        this.c = qv9Var;
    }

    @Override
    public final void run() {
        ew9 ew9Var;
        switch (this.a) {
            case 0:
                ov9 ov9Var = this.b;
                qv9 qv9Var = this.c;
                ov9Var.getClass();
                hv9 hv9Var = new hv9(ov9Var, qv9Var, (byte) 3);
                Handler handler = ov9Var.n;
                if (handler != null) {
                    handler.post(hv9Var);
                    return;
                }
                return;
            case 1:
                ov9 ov9Var2 = this.b;
                qv9 qv9Var2 = this.c;
                ov9Var2.getClass();
                hv9 hv9Var2 = new hv9(ov9Var2, qv9Var2, (byte) 2);
                Handler handler2 = ov9Var2.n;
                if (handler2 != null) {
                    handler2.post(hv9Var2);
                    return;
                }
                return;
            case 2:
                ov9 ov9Var3 = this.b;
                qv9 qv9Var3 = this.c;
                if (ov9Var3.V && !ov9Var3.Z && ov9Var3.w == qv9Var3) {
                    ov9Var3.f();
                    if (ov9Var3.i0 == 0) {
                        ov9Var3.i0 = qv9Var3.f;
                    }
                    rv9 rv9Var = ov9Var3.j;
                    rv9Var.b("common A/V start completed: segmentElapsedMs=" + ov9.y(ov9Var3.G0));
                    ox9 ox9Var = (ox9) ov9Var3.k.b;
                    ox9Var.i.post(new ax9(ox9Var, (byte) 2));
                    return;
                }
                return;
            default:
                ov9 ov9Var4 = this.b;
                qv9 qv9Var4 = this.c;
                if (ov9Var4.V && !ov9Var4.Z && ov9Var4.w == qv9Var4 && ov9Var4.z != null && (ew9Var = ov9Var4.v) != null) {
                    try {
                        long j = qv9Var4.G;
                        if (j > 0) {
                            ew9Var.z = j;
                            ew9Var.t0 = -1L;
                            ew9Var.u0 = 0L;
                            ew9Var.v0 = -1L;
                            ew9Var.A = Long.MAX_VALUE;
                            ew9Var.Y0 = true;
                            rv9 rv9Var2 = ov9Var4.j;
                            rv9Var2.b("common A/V start armed; waiting for next camera frame: segmentElapsedMs=" + ov9.y(ov9Var4.G0));
                            return;
                        }
                        throw new IllegalArgumentException("Invalid recording time origin");
                    } catch (RuntimeException e) {
                        ov9Var4.f();
                        ov9Var4.R(e);
                        return;
                    }
                }
                return;
        }
    }
}
