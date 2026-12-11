package defpackage;

import android.view.ViewGroup;
public final class d38 extends xe9 {
    @Override
    public final boolean D(zf9 zf9Var) {
        return true;
    }

    @Override
    public final int b() {
        return c38.a().size();
    }

    @Override
    public final void t(zf9 zf9Var, int i) {
        s28 s28Var = (s28) zf9Var.a;
        c38 c38Var = (c38) c38.a().get(i);
        s28Var.getClass();
        s28Var.setTypeface(c38Var.b());
        String str = c38Var.c;
        if (str == null) {
            str = jh6.N0(c38Var.b);
        }
        s28Var.setText(str);
    }

    @Override
    public final zf9 x(ViewGroup viewGroup, int i) {
        s28 s28Var = new s28(viewGroup.getContext());
        s28Var.setLayoutParams(new lf9(-1, -2));
        return new zf9(s28Var);
    }
}
