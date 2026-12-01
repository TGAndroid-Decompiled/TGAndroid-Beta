package defpackage;

import android.view.ViewGroup;
public final class b08 extends pb9 {
    @Override
    public final boolean D(vc9 vc9Var) {
        return true;
    }

    @Override
    public final int b() {
        return a08.a().size();
    }

    @Override
    public final void t(vc9 vc9Var, int i) {
        qz7 qz7Var = (qz7) vc9Var.a;
        a08 a08Var = (a08) a08.a().get(i);
        qz7Var.getClass();
        qz7Var.setTypeface(a08Var.b());
        String str = a08Var.c;
        if (str == null) {
            str = ue6.N0(a08Var.b);
        }
        qz7Var.setText(str);
    }

    @Override
    public final vc9 x(ViewGroup viewGroup, int i) {
        qz7 qz7Var = new qz7(viewGroup.getContext());
        qz7Var.setLayoutParams(new hc9(-1, -2));
        return new vc9(qz7Var);
    }
}
