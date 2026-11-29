package defpackage;

import android.view.ViewGroup;
public final class ey7 extends t99 {
    @Override
    public final boolean D(xa9 xa9Var) {
        return true;
    }

    @Override
    public final int b() {
        return dy7.a().size();
    }

    @Override
    public final void t(xa9 xa9Var, int i) {
        tx7 tx7Var = (tx7) xa9Var.a;
        dy7 dy7Var = (dy7) dy7.a().get(i);
        tx7Var.getClass();
        tx7Var.setTypeface(dy7Var.b());
        String str = dy7Var.c;
        if (str == null) {
            str = nd6.N0(dy7Var.b);
        }
        tx7Var.setText(str);
    }

    @Override
    public final xa9 x(ViewGroup viewGroup, int i) {
        tx7 tx7Var = new tx7(viewGroup.getContext());
        tx7Var.setLayoutParams(new ja9(-1, -2));
        return new xa9(tx7Var);
    }
}
