package defpackage;
public final class ui3 implements zj7 {
    public final byte a;
    public final xl3 b;

    public ui3(xl3 xl3Var, byte b) {
        this.a = b;
        this.b = xl3Var;
    }

    @Override
    public final void a(int i) {
        byte b = this.a;
        boolean z = true;
        xl3 xl3Var = this.b;
        switch (b) {
            case 0:
                if (i == 0) {
                    z = false;
                }
                xl3Var.W1 = z;
                qh7.f1().edit().putBoolean("askAboutContacts", xl3Var.W1).apply();
                xl3Var.B2(false);
                return;
            default:
                if (i == 0) {
                    z = false;
                }
                xl3Var.W1 = z;
                qh7.f1().edit().putBoolean("askAboutContacts", xl3Var.W1).commit();
                xl3Var.B2(false);
                return;
        }
    }
}
