package defpackage;

import android.view.ViewGroup;
public final class ab8 extends an9 {
    @Override
    public final boolean D(co9 co9Var) {
        return true;
    }

    @Override
    public final int b() {
        return za8.a().size();
    }

    @Override
    public final void t(co9 co9Var, int i) {
        oa8 oa8Var = (oa8) co9Var.a;
        za8 za8Var = (za8) za8.a().get(i);
        oa8Var.getClass();
        oa8Var.setTypeface(za8Var.b());
        String str = za8Var.c;
        if (str == null) {
            str = on6.N0(za8Var.b);
        }
        oa8Var.setText(str);
    }

    @Override
    public final co9 x(ViewGroup viewGroup, int i) {
        oa8 oa8Var = new oa8(viewGroup.getContext());
        oa8Var.setLayoutParams(new on9(-1, -2));
        return new co9(oa8Var);
    }
}
