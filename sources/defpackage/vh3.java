package defpackage;
public final class vh3 implements pi7 {
    public final byte a;
    public final yk3 b;

    public vh3(yk3 yk3Var, byte b) {
        this.a = b;
        this.b = yk3Var;
    }

    @Override
    public final void a(int i) {
        byte b = this.a;
        boolean z = true;
        yk3 yk3Var = this.b;
        switch (b) {
            case 0:
                if (i == 0) {
                    z = false;
                }
                yk3Var.W1 = z;
                fg7.f1().edit().putBoolean("askAboutContacts", yk3Var.W1).apply();
                yk3Var.B2(false);
                return;
            default:
                if (i == 0) {
                    z = false;
                }
                yk3Var.W1 = z;
                fg7.f1().edit().putBoolean("askAboutContacts", yk3Var.W1).commit();
                yk3Var.B2(false);
                return;
        }
    }
}
