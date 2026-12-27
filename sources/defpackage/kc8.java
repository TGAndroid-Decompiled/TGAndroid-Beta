package defpackage;

import android.view.ViewGroup;
public final class kc8 extends no9 {
    @Override
    public final boolean D(pp9 pp9Var) {
        return true;
    }

    @Override
    public final int b() {
        return jc8.a().size();
    }

    @Override
    public final void t(pp9 pp9Var, int i) {
        zb8 zb8Var = (zb8) pp9Var.a;
        jc8 jc8Var = (jc8) jc8.a().get(i);
        zb8Var.getClass();
        zb8Var.setTypeface(jc8Var.b());
        String str = jc8Var.c;
        if (str == null) {
            str = qo6.N0(jc8Var.b);
        }
        zb8Var.setText(str);
    }

    @Override
    public final pp9 x(ViewGroup viewGroup, int i) {
        zb8 zb8Var = new zb8(viewGroup.getContext());
        zb8Var.setLayoutParams(new bp9(-1, -2));
        return new pp9(zb8Var);
    }
}
