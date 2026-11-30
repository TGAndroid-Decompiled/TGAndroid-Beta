package defpackage;
public final class ch3 implements oh7 {
    public final byte a;
    public final gk3 b;

    public ch3(gk3 gk3Var, byte b) {
        this.a = b;
        this.b = gk3Var;
    }

    @Override
    public final void a(int i) {
        byte b = this.a;
        boolean z = true;
        gk3 gk3Var = this.b;
        switch (b) {
            case 0:
                if (i == 0) {
                    z = false;
                }
                gk3Var.W1 = z;
                ef7.f1().edit().putBoolean("askAboutContacts", gk3Var.W1).apply();
                gk3Var.B2(false);
                return;
            default:
                if (i == 0) {
                    z = false;
                }
                gk3Var.W1 = z;
                ef7.f1().edit().putBoolean("askAboutContacts", gk3Var.W1).commit();
                gk3Var.B2(false);
                return;
        }
    }
}
