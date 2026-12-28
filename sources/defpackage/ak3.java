package defpackage;
public final class ak3 implements ql7 {
    public final byte a;
    public final zm3 b;

    public ak3(zm3 zm3Var, byte b) {
        this.a = b;
        this.b = zm3Var;
    }

    @Override
    public final void a(int i) {
        byte b = this.a;
        boolean z = true;
        zm3 zm3Var = this.b;
        switch (b) {
            case 0:
                if (i == 0) {
                    z = false;
                }
                zm3Var.Z1 = z;
                gj7.h1().edit().putBoolean("askAboutContacts", zm3Var.Z1).apply();
                zm3Var.J2(false);
                return;
            default:
                if (i == 0) {
                    z = false;
                }
                zm3Var.Z1 = z;
                gj7.h1().edit().putBoolean("askAboutContacts", zm3Var.Z1).commit();
                zm3Var.J2(false);
                return;
        }
    }
}
