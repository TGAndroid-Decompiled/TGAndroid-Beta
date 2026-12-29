package defpackage;
public final class j68 extends bh9 {
    @Override
    public final boolean D(ci9 ci9Var) {
        return true;
    }

    @Override
    public final int b() {
        return i68.a().size();
    }

    @Override
    public final void t(ci9 ci9Var, int i) {
        y58 y58Var = (y58) ci9Var.a;
        i68 i68Var = (i68) i68.a().get(i);
        y58Var.getClass();
        y58Var.setTypeface(i68Var.b());
        String str = i68Var.c;
        if (str == null) {
            str = fj6.N0(i68Var.b);
        }
        y58Var.setText(str);
    }
}
