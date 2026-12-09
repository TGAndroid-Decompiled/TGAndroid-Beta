package defpackage;

import android.view.ViewGroup;
public final class p38 extends gf9 {
    @Override
    public final boolean D(ig9 ig9Var) {
        return true;
    }

    @Override
    public final int b() {
        return o38.a().size();
    }

    @Override
    public final void t(ig9 ig9Var, int i) {
        e38 e38Var = (e38) ig9Var.a;
        o38 o38Var = (o38) o38.a().get(i);
        e38Var.getClass();
        e38Var.setTypeface(o38Var.b());
        String str = o38Var.c;
        if (str == null) {
            str = kh6.N0(o38Var.b);
        }
        e38Var.setText(str);
    }

    @Override
    public final ig9 x(ViewGroup viewGroup, int i) {
        e38 e38Var = new e38(viewGroup.getContext());
        e38Var.setLayoutParams(new uf9(-1, -2));
        return new ig9(e38Var);
    }
}
