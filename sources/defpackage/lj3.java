package defpackage;
public final class lj3 implements xm7 {
    public final byte a;
    public final om3 b;

    public lj3(om3 om3Var, byte b) {
        this.a = b;
        this.b = om3Var;
    }

    @Override
    public final void a(int i) {
        byte b = this.a;
        boolean z = true;
        om3 om3Var = this.b;
        switch (b) {
            case 0:
                if (i == 0) {
                    z = false;
                }
                om3Var.W1 = z;
                pk7.f1().edit().putBoolean("askAboutContacts", om3Var.W1).apply();
                om3Var.C2(false);
                return;
            default:
                if (i == 0) {
                    z = false;
                }
                om3Var.W1 = z;
                pk7.f1().edit().putBoolean("askAboutContacts", om3Var.W1).commit();
                om3Var.C2(false);
                return;
        }
    }
}
