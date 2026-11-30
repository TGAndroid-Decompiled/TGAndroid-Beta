package defpackage;

import android.view.ViewGroup;
public final class az7 extends qa9 {
    @Override
    public final boolean D(ub9 ub9Var) {
        return true;
    }

    @Override
    public final int b() {
        return zy7.a().size();
    }

    @Override
    public final void t(ub9 ub9Var, int i) {
        py7 py7Var = (py7) ub9Var.a;
        zy7 zy7Var = (zy7) zy7.a().get(i);
        py7Var.getClass();
        py7Var.setTypeface(zy7Var.b());
        String str = zy7Var.c;
        if (str == null) {
            str = xd6.N0(zy7Var.b);
        }
        py7Var.setText(str);
    }

    @Override
    public final ub9 x(ViewGroup viewGroup, int i) {
        py7 py7Var = new py7(viewGroup.getContext());
        py7Var.setLayoutParams(new gb9(-1, -2));
        return new ub9(py7Var);
    }
}
