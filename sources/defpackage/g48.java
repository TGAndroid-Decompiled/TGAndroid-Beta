package defpackage;

import android.view.ViewGroup;
public final class g48 extends zf9 {
    @Override
    public final boolean D(bh9 bh9Var) {
        return true;
    }

    @Override
    public final int b() {
        return f48.a().size();
    }

    @Override
    public final void t(bh9 bh9Var, int i) {
        u38 u38Var = (u38) bh9Var.a;
        f48 f48Var = (f48) f48.a().get(i);
        u38Var.getClass();
        u38Var.setTypeface(f48Var.b());
        String str = f48Var.c;
        if (str == null) {
            str = fi6.N0(f48Var.b);
        }
        u38Var.setText(str);
    }

    @Override
    public final bh9 x(ViewGroup viewGroup, int i) {
        u38 u38Var = new u38(viewGroup.getContext());
        u38Var.setLayoutParams(new ng9(-1, -2));
        return new bh9(u38Var);
    }
}
