package defpackage;

import android.view.ViewGroup;
public final class c28 extends sd9 {
    @Override
    public final boolean D(ue9 ue9Var) {
        return true;
    }

    @Override
    public final int b() {
        return b28.a().size();
    }

    @Override
    public final void t(ue9 ue9Var, int i) {
        r18 r18Var = (r18) ue9Var.a;
        b28 b28Var = (b28) b28.a().get(i);
        r18Var.getClass();
        r18Var.setTypeface(b28Var.b());
        String str = b28Var.c;
        if (str == null) {
            str = ag6.N0(b28Var.b);
        }
        r18Var.setText(str);
    }

    @Override
    public final ue9 x(ViewGroup viewGroup, int i) {
        r18 r18Var = new r18(viewGroup.getContext());
        r18Var.setLayoutParams(new ge9(-1, -2));
        return new ue9(r18Var);
    }
}
