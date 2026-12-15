package defpackage;
public final class lj3 implements pl7 {
    public final byte a;
    public final nm3 b;

    public lj3(nm3 nm3Var, byte b) {
        this.a = b;
        this.b = nm3Var;
    }

    @Override
    public final void a(int i) {
        byte b = this.a;
        boolean z = true;
        nm3 nm3Var = this.b;
        switch (b) {
            case 0:
                if (i == 0) {
                    z = false;
                }
                nm3Var.W1 = z;
                ij7.f1().edit().putBoolean("askAboutContacts", nm3Var.W1).apply();
                nm3Var.C2(false);
                return;
            default:
                if (i == 0) {
                    z = false;
                }
                nm3Var.W1 = z;
                ij7.f1().edit().putBoolean("askAboutContacts", nm3Var.W1).commit();
                nm3Var.C2(false);
                return;
        }
    }
}
