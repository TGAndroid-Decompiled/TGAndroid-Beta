package defpackage;

import android.view.ViewGroup;
public final class j28 extends be9 {
    @Override
    public final boolean D(ef9 ef9Var) {
        return true;
    }

    @Override
    public final int b() {
        return i28.a().size();
    }

    @Override
    public final void t(ef9 ef9Var, int i) {
        y18 y18Var = (y18) ef9Var.a;
        i28 i28Var = (i28) i28.a().get(i);
        y18Var.getClass();
        y18Var.setTypeface(i28Var.b());
        String str = i28Var.c;
        if (str == null) {
            str = fg6.N0(i28Var.b);
        }
        y18Var.setText(str);
    }

    @Override
    public final ef9 x(ViewGroup viewGroup, int i) {
        y18 y18Var = new y18(viewGroup.getContext());
        y18Var.setLayoutParams(new qe9(-1, -2));
        return new ef9(y18Var);
    }
}
