package defpackage;
public final class pi3 implements ij7 {
    public final byte a;
    public final sl3 b;

    public pi3(sl3 sl3Var, byte b) {
        this.a = b;
        this.b = sl3Var;
    }

    @Override
    public final void a(int i) {
        byte b = this.a;
        boolean z = true;
        sl3 sl3Var = this.b;
        switch (b) {
            case 0:
                if (i == 0) {
                    z = false;
                }
                sl3Var.W1 = z;
                ah7.f1().edit().putBoolean("askAboutContacts", sl3Var.W1).apply();
                sl3Var.C2(false);
                return;
            default:
                if (i == 0) {
                    z = false;
                }
                sl3Var.W1 = z;
                ah7.f1().edit().putBoolean("askAboutContacts", sl3Var.W1).commit();
                sl3Var.C2(false);
                return;
        }
    }
}
