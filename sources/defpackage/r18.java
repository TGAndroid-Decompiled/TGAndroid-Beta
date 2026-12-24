package defpackage;
public final class r18 implements ja6, dc1 {
    public final ea6 a;
    public final zt4 b;
    public s18 c;
    public final t18 d;

    public r18(t18 t18Var, ea6 ea6Var, zt4 zt4Var) {
        zt4Var.getClass();
        this.d = t18Var;
        this.a = ea6Var;
        this.b = zt4Var;
        ea6Var.a(this);
    }

    @Override
    public final void b(ma6 ma6Var, ca6 ca6Var) {
        if (ca6Var == ca6.ON_START) {
            t18 t18Var = this.d;
            kt ktVar = t18Var.b;
            zt4 zt4Var = this.b;
            ktVar.addLast(zt4Var);
            s18 s18Var = new s18(t18Var, zt4Var);
            zt4Var.b.add(s18Var);
            t18Var.c();
            zt4Var.c = new x23(0, t18Var, t18.class, "updateEnabledCallbacks", "updateEnabledCallbacks()V", 0, (byte) 4);
            this.c = s18Var;
        } else if (ca6Var == ca6.ON_STOP) {
            s18 s18Var2 = this.c;
            if (s18Var2 != null) {
                s18Var2.cancel();
            }
        } else if (ca6Var == ca6.ON_DESTROY) {
            cancel();
        }
    }

    @Override
    public final void cancel() {
        this.a.b(this);
        this.b.b.remove(this);
        s18 s18Var = this.c;
        if (s18Var != null) {
            s18Var.cancel();
        }
        this.c = null;
    }
}
