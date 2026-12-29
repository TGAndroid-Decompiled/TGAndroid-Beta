package defpackage;
public final class bk3 implements vm7 {
    public final byte a;
    public final an3 b;

    public bk3(an3 an3Var, byte b) {
        this.a = b;
        this.b = an3Var;
    }

    @Override
    public final void a(int i) {
        byte b = this.a;
        boolean z = true;
        an3 an3Var = this.b;
        switch (b) {
            case 0:
                if (i == 0) {
                    z = false;
                }
                an3Var.Z1 = z;
                mk7.h1().edit().putBoolean("askAboutContacts", an3Var.Z1).apply();
                an3Var.J2(false);
                return;
            default:
                if (i == 0) {
                    z = false;
                }
                an3Var.Z1 = z;
                mk7.h1().edit().putBoolean("askAboutContacts", an3Var.Z1).commit();
                an3Var.J2(false);
                return;
        }
    }
}
