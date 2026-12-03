package defpackage;

import android.view.ViewGroup;
public final class u08 extends kc9 {
    @Override
    public final boolean D(od9 od9Var) {
        return true;
    }

    @Override
    public final int b() {
        return t08.a().size();
    }

    @Override
    public final void t(od9 od9Var, int i) {
        j08 j08Var = (j08) od9Var.a;
        t08 t08Var = (t08) t08.a().get(i);
        j08Var.getClass();
        j08Var.setTypeface(t08Var.b());
        String str = t08Var.c;
        if (str == null) {
            str = of6.N0(t08Var.b);
        }
        j08Var.setText(str);
    }

    @Override
    public final od9 x(ViewGroup viewGroup, int i) {
        j08 j08Var = new j08(viewGroup.getContext());
        j08Var.setLayoutParams(new ad9(-1, -2));
        return new od9(j08Var);
    }
}
