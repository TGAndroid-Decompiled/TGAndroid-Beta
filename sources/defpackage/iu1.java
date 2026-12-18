package defpackage;
public final class iu1 implements Runnable {
    public final byte a;
    public final ju1 b;

    public iu1(ju1 ju1Var, byte b) {
        this.a = b;
        this.b = ju1Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ju1 ju1Var = this.b;
        switch (b) {
            case 0:
                ot1 ot1Var = ju1Var.L.d0;
                if (ot1Var != null) {
                    ot1Var.q1();
                    return;
                }
                return;
            default:
                ot1 ot1Var2 = ju1Var.L.d0;
                if (ot1Var2 != null) {
                    ot1Var2.X0 = false;
                    s02 s02Var = ot1Var2.Y0;
                    if (s02Var != null) {
                        s02Var.s(false);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
