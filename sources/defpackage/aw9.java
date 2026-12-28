package defpackage;
public final class aw9 implements Runnable {
    public final byte a;
    public final ew9 b;

    public aw9(ew9 ew9Var, byte b) {
        this.a = b;
        this.b = ew9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ew9 ew9Var = this.b;
        switch (b) {
            case 0:
                if (ew9Var.W0) {
                    try {
                        if (ew9Var.Z == null) {
                            ew9Var.Z = new fb6();
                        }
                        if (ew9Var.p && ew9Var.Y == null) {
                            ew9Var.Y = new pw9();
                        }
                        if (ew9Var.a0 == null) {
                            ew9Var.a0 = new ay9();
                            return;
                        }
                        return;
                    } catch (RuntimeException e) {
                        ew9Var.z(e);
                        return;
                    }
                }
                return;
            case 1:
                ew9Var.j();
                return;
            case 2:
                ew9Var.L1 = 0L;
                ew9Var.I();
                return;
            case 3:
                ew9Var.j2 = false;
                if (ew9Var.W0) {
                    if (ew9Var.N0 && ew9Var.z0 != 0) {
                        ew9Var.j();
                        return;
                    } else if (ew9Var.d0 != 0) {
                        ew9Var.g();
                        ew9Var.s();
                        return;
                    } else {
                        return;
                    }
                }
                return;
            case 4:
                ew9Var.I();
                return;
            default:
                if (ew9Var.z0 != 0) {
                    ew9Var.y0 = true;
                    return;
                }
                return;
        }
    }
}
