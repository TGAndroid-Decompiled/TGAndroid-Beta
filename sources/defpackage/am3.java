package defpackage;
public final class am3 implements lr7 {
    public final byte a;
    public final bp3 b;

    public am3(bp3 bp3Var, byte b) {
        this.a = b;
        this.b = bp3Var;
    }

    @Override
    public final void a(int i) {
        byte b = this.a;
        boolean z = true;
        bp3 bp3Var = this.b;
        switch (b) {
            case 0:
                if (i == 0) {
                    z = false;
                }
                bp3Var.Z1 = z;
                ep7.f1().edit().putBoolean("askAboutContacts", bp3Var.Z1).apply();
                bp3Var.J2(false);
                return;
            default:
                if (i == 0) {
                    z = false;
                }
                bp3Var.Z1 = z;
                ep7.f1().edit().putBoolean("askAboutContacts", bp3Var.Z1).commit();
                bp3Var.J2(false);
                return;
        }
    }
}
