package defpackage;
public final class ki3 implements pi7 {
    public final byte a;
    public final jl3 b;

    public ki3(jl3 jl3Var, byte b) {
        this.a = b;
        this.b = jl3Var;
    }

    @Override
    public final void a(int i) {
        byte b = this.a;
        boolean z = true;
        jl3 jl3Var = this.b;
        switch (b) {
            case 0:
                if (i == 0) {
                    z = false;
                }
                jl3Var.Z1 = z;
                gg7.h1().edit().putBoolean("askAboutContacts", jl3Var.Z1).apply();
                jl3Var.J2(false);
                return;
            default:
                if (i == 0) {
                    z = false;
                }
                jl3Var.Z1 = z;
                gg7.h1().edit().putBoolean("askAboutContacts", jl3Var.Z1).commit();
                jl3Var.J2(false);
                return;
        }
    }
}
