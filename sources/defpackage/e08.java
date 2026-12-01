package defpackage;

import android.view.ViewGroup;
public final class e08 extends sb9 {
    @Override
    public final boolean D(yc9 yc9Var) {
        return true;
    }

    @Override
    public final int b() {
        return d08.a().size();
    }

    @Override
    public final void t(yc9 yc9Var, int i) {
        tz7 tz7Var = (tz7) yc9Var.a;
        d08 d08Var = (d08) d08.a().get(i);
        tz7Var.getClass();
        tz7Var.setTypeface(d08Var.b());
        String str = d08Var.c;
        if (str == null) {
            str = ve6.N0(d08Var.b);
        }
        tz7Var.setText(str);
    }

    @Override
    public final yc9 x(ViewGroup viewGroup, int i) {
        tz7 tz7Var = new tz7(viewGroup.getContext());
        tz7Var.setLayoutParams(new kc9(-1, -2));
        return new yc9(tz7Var);
    }
}
