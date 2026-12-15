package defpackage;

import android.view.ViewGroup;
public final class n48 extends fg9 {
    @Override
    public final boolean D(hh9 hh9Var) {
        return true;
    }

    @Override
    public final int b() {
        return m48.a().size();
    }

    @Override
    public final void t(hh9 hh9Var, int i) {
        b48 b48Var = (b48) hh9Var.a;
        m48 m48Var = (m48) m48.a().get(i);
        b48Var.getClass();
        b48Var.setTypeface(m48Var.b());
        String str = m48Var.c;
        if (str == null) {
            str = ki6.N0(m48Var.b);
        }
        b48Var.setText(str);
    }

    @Override
    public final hh9 x(ViewGroup viewGroup, int i) {
        b48 b48Var = new b48(viewGroup.getContext());
        b48Var.setLayoutParams(new tg9(-1, -2));
        return new hh9(b48Var);
    }
}
