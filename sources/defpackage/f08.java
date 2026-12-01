package defpackage;

import android.view.ViewGroup;
public final class f08 extends tb9 {
    @Override
    public final boolean D(zc9 zc9Var) {
        return true;
    }

    @Override
    public final int b() {
        return e08.a().size();
    }

    @Override
    public final void t(zc9 zc9Var, int i) {
        uz7 uz7Var = (uz7) zc9Var.a;
        e08 e08Var = (e08) e08.a().get(i);
        uz7Var.getClass();
        uz7Var.setTypeface(e08Var.b());
        String str = e08Var.c;
        if (str == null) {
            str = ue6.N0(e08Var.b);
        }
        uz7Var.setText(str);
    }

    @Override
    public final zc9 x(ViewGroup viewGroup, int i) {
        uz7 uz7Var = new uz7(viewGroup.getContext());
        uz7Var.setLayoutParams(new lc9(-1, -2));
        return new zc9(uz7Var);
    }
}
