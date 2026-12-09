package defpackage;
public final class fm3 implements Runnable {
    public final byte a;
    public final mm3 b;

    public fm3(mm3 mm3Var, byte b) {
        this.a = b;
        this.b = mm3Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        mm3 mm3Var = this.b;
        switch (b) {
            case 0:
                for (am3 am3Var : mm3Var.S.f0) {
                    ((ra6) am3Var.a.getLayoutManager()).u = false;
                }
                return;
            default:
                mm3Var.K();
                return;
        }
    }
}
