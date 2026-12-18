package defpackage;
public final class rnd extends qnd {
    public rnd() {
    }

    @Override
    public void c(int i, u16 u16Var) {
        this.c.setInsets(bod.a(i), u16Var.d());
    }

    @Override
    public void d(int i, u16 u16Var) {
        this.c.setInsetsIgnoringVisibility(bod.a(i), u16Var.d());
    }

    @Override
    public void j(int i, boolean z) {
        this.c.setVisible(bod.a(i), z);
    }

    public rnd(cod codVar) {
        super(codVar);
    }
}
