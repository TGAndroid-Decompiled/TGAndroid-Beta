package defpackage;
public final class vr9 implements Runnable {
    public final byte a;
    public final zr9 b;

    public vr9(zr9 zr9Var, byte b) {
        this.a = b;
        this.b = zr9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        zr9 zr9Var = this.b;
        switch (b) {
            case 0:
                if (zr9Var.W0) {
                    try {
                        if (zr9Var.Z == null) {
                            zr9Var.Z = new y76();
                        }
                        if (zr9Var.p && zr9Var.Y == null) {
                            zr9Var.Y = new ks9();
                        }
                        if (zr9Var.a0 == null) {
                            zr9Var.a0 = new vt9();
                            return;
                        }
                        return;
                    } catch (RuntimeException e) {
                        zr9Var.z(e);
                        return;
                    }
                }
                return;
            case 1:
                zr9Var.j();
                return;
            case 2:
                zr9Var.L1 = 0L;
                zr9Var.I();
                return;
            case 3:
                zr9Var.j2 = false;
                if (zr9Var.W0) {
                    if (zr9Var.N0 && zr9Var.z0 != 0) {
                        zr9Var.j();
                        return;
                    } else if (zr9Var.d0 != 0) {
                        zr9Var.g();
                        zr9Var.s();
                        return;
                    } else {
                        return;
                    }
                }
                return;
            case 4:
                zr9Var.I();
                return;
            default:
                if (zr9Var.z0 != 0) {
                    zr9Var.y0 = true;
                    return;
                }
                return;
        }
    }
}
