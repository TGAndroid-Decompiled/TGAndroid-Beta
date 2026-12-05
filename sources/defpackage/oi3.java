package defpackage;
public final class oi3 implements tj7 {
    public final byte a;
    public final rl3 b;

    public oi3(rl3 rl3Var, byte b) {
        this.a = b;
        this.b = rl3Var;
    }

    @Override
    public final void a(int i) {
        byte b = this.a;
        boolean z = true;
        rl3 rl3Var = this.b;
        switch (b) {
            case 0:
                if (i == 0) {
                    z = false;
                }
                rl3Var.W1 = z;
                kh7.f1().edit().putBoolean("askAboutContacts", rl3Var.W1).apply();
                rl3Var.C2(false);
                return;
            default:
                if (i == 0) {
                    z = false;
                }
                rl3Var.W1 = z;
                kh7.f1().edit().putBoolean("askAboutContacts", rl3Var.W1).commit();
                rl3Var.C2(false);
                return;
        }
    }
}
