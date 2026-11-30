package defpackage;

import android.view.ViewGroup;
public final class tx7 extends k99 {
    @Override
    public final boolean D(na9 na9Var) {
        return true;
    }

    @Override
    public final int b() {
        return sx7.a().size();
    }

    @Override
    public final void t(na9 na9Var, int i) {
        ix7 ix7Var = (ix7) na9Var.a;
        sx7 sx7Var = (sx7) sx7.a().get(i);
        ix7Var.getClass();
        ix7Var.setTypeface(sx7Var.b());
        String str = sx7Var.c;
        if (str == null) {
            str = sc6.N0(sx7Var.b);
        }
        ix7Var.setText(str);
    }

    @Override
    public final na9 x(ViewGroup viewGroup, int i) {
        ix7 ix7Var = new ix7(viewGroup.getContext());
        ix7Var.setLayoutParams(new z99(-1, -2));
        return new na9(ix7Var);
    }
}
