package defpackage;
public final class q48 extends jf9 {
    @Override
    public final boolean D(kg9 kg9Var) {
        return true;
    }

    @Override
    public final int b() {
        return p48.a().size();
    }

    @Override
    public final void t(kg9 kg9Var, int i) {
        f48 f48Var = (f48) kg9Var.a;
        p48 p48Var = (p48) p48.a().get(i);
        f48Var.getClass();
        f48Var.setTypeface(p48Var.b());
        String str = p48Var.c;
        if (str == null) {
            str = ki6.N0(p48Var.b);
        }
        f48Var.setText(str);
    }
}
