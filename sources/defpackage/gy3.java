package defpackage;
public final class gy3 implements Runnable {
    public final byte a;
    public final iy3 b;
    public final jy3 c;

    public gy3(iy3 iy3Var, jy3 jy3Var, byte b) {
        this.a = b;
        this.b = iy3Var;
        this.c = jy3Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        jy3 jy3Var = this.c;
        iy3 iy3Var = this.b;
        switch (b) {
            case 0:
                jy3Var.J(iy3Var.a, iy3Var.b);
                return;
            default:
                jy3Var.z(iy3Var.a, iy3Var.b);
                return;
        }
    }
}
