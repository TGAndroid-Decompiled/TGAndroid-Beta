package defpackage;
public final class fn3 implements xs7 {
    public final byte a;
    public final gq3 b;

    public fn3(gq3 gq3Var, byte b) {
        this.a = b;
        this.b = gq3Var;
    }

    @Override
    public final void a(int i) {
        byte b = this.a;
        boolean z = true;
        gq3 gq3Var = this.b;
        switch (b) {
            case 0:
                if (i == 0) {
                    z = false;
                }
                gq3Var.Z1 = z;
                pq7.g1().edit().putBoolean("askAboutContacts", gq3Var.Z1).apply();
                gq3Var.J2(false);
                return;
            default:
                if (i == 0) {
                    z = false;
                }
                gq3Var.Z1 = z;
                pq7.g1().edit().putBoolean("askAboutContacts", gq3Var.Z1).commit();
                gq3Var.J2(false);
                return;
        }
    }
}
