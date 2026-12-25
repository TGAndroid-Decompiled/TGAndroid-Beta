package defpackage;
public final class dn3 implements js7 {
    public final byte a;
    public final eq3 b;

    public dn3(eq3 eq3Var, byte b) {
        this.a = b;
        this.b = eq3Var;
    }

    @Override
    public final void a(int i) {
        byte b = this.a;
        boolean z = true;
        eq3 eq3Var = this.b;
        switch (b) {
            case 0:
                if (i == 0) {
                    z = false;
                }
                eq3Var.Z1 = z;
                cq7.h1().edit().putBoolean("askAboutContacts", eq3Var.Z1).apply();
                eq3Var.J2(false);
                return;
            default:
                if (i == 0) {
                    z = false;
                }
                eq3Var.Z1 = z;
                cq7.h1().edit().putBoolean("askAboutContacts", eq3Var.Z1).commit();
                eq3Var.J2(false);
                return;
        }
    }
}
