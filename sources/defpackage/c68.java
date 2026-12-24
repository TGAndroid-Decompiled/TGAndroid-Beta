package defpackage;

import android.view.ViewGroup;
public final class c68 extends ai9 {
    @Override
    public final boolean D(cj9 cj9Var) {
        return true;
    }

    @Override
    public final int b() {
        return b68.a().size();
    }

    @Override
    public final void t(cj9 cj9Var, int i) {
        q58 q58Var = (q58) cj9Var.a;
        b68 b68Var = (b68) b68.a().get(i);
        q58Var.getClass();
        q58Var.setTypeface(b68Var.b());
        String str = b68Var.c;
        if (str == null) {
            str = wi6.N0(b68Var.b);
        }
        q58Var.setText(str);
    }

    @Override
    public final cj9 x(ViewGroup viewGroup, int i) {
        q58 q58Var = new q58(viewGroup.getContext());
        q58Var.setLayoutParams(new oi9(-1, -2));
        return new cj9(q58Var);
    }
}
