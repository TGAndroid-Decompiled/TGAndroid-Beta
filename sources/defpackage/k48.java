package defpackage;

import android.view.ViewGroup;
public final class k48 extends cg9 {
    @Override
    public final boolean D(eh9 eh9Var) {
        return true;
    }

    @Override
    public final int b() {
        return j48.a().size();
    }

    @Override
    public final void t(eh9 eh9Var, int i) {
        y38 y38Var = (y38) eh9Var.a;
        j48 j48Var = (j48) j48.a().get(i);
        y38Var.getClass();
        y38Var.setTypeface(j48Var.b());
        String str = j48Var.c;
        if (str == null) {
            str = hi6.N0(j48Var.b);
        }
        y38Var.setText(str);
    }

    @Override
    public final eh9 x(ViewGroup viewGroup, int i) {
        y38 y38Var = new y38(viewGroup.getContext());
        y38Var.setLayoutParams(new qg9(-1, -2));
        return new eh9(y38Var);
    }
}
