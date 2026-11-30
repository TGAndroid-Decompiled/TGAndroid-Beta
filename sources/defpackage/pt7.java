package defpackage;
public final class pt7 implements ua1 {
    public final zq4 a;
    public final qt7 b;

    public pt7(qt7 qt7Var, zq4 zq4Var) {
        this.b = qt7Var;
        this.a = zq4Var;
    }

    @Override
    public final void cancel() {
        qt7 qt7Var = this.b;
        ks ksVar = qt7Var.b;
        zq4 zq4Var = this.a;
        ksVar.remove(zq4Var);
        if (us5.a(qt7Var.c, zq4Var)) {
            zq4Var.a();
            qt7Var.c = null;
        }
        zq4Var.b.remove(this);
        ps4 ps4Var = zq4Var.c;
        if (ps4Var != null) {
            ps4Var.invoke();
        }
        zq4Var.c = null;
    }
}
