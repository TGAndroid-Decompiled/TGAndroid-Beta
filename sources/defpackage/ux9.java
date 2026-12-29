package defpackage;
public final class ux9 implements Runnable {
    public final byte a;
    public final yx9 b;

    public ux9(yx9 yx9Var, byte b) {
        this.a = b;
        this.b = yx9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        yx9 yx9Var = this.b;
        switch (b) {
            case 0:
                if (yx9Var.W0) {
                    try {
                        if (yx9Var.Z == null) {
                            yx9Var.Z = new jb6();
                        }
                        if (yx9Var.p && yx9Var.Y == null) {
                            yx9Var.Y = new jy9();
                        }
                        if (yx9Var.a0 == null) {
                            yx9Var.a0 = new tz9();
                            return;
                        }
                        return;
                    } catch (RuntimeException e) {
                        yx9Var.z(e);
                        return;
                    }
                }
                return;
            case 1:
                yx9Var.j();
                return;
            case 2:
                yx9Var.L1 = 0L;
                yx9Var.I();
                return;
            case 3:
                yx9Var.j2 = false;
                if (yx9Var.W0) {
                    if (yx9Var.N0 && yx9Var.z0 != 0) {
                        yx9Var.j();
                        return;
                    } else if (yx9Var.d0 != 0) {
                        yx9Var.g();
                        yx9Var.s();
                        return;
                    } else {
                        return;
                    }
                }
                return;
            case 4:
                yx9Var.I();
                return;
            default:
                if (yx9Var.z0 != 0) {
                    yx9Var.y0 = true;
                    return;
                }
                return;
        }
    }
}
