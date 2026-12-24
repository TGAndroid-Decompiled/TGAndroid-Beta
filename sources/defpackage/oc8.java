package defpackage;

import android.view.ViewGroup;
public final class oc8 extends to9 {
    @Override
    public final boolean D(vp9 vp9Var) {
        return true;
    }

    @Override
    public final int b() {
        return nc8.a().size();
    }

    @Override
    public final void t(vp9 vp9Var, int i) {
        dc8 dc8Var = (dc8) vp9Var.a;
        nc8 nc8Var = (nc8) nc8.a().get(i);
        dc8Var.getClass();
        dc8Var.setTypeface(nc8Var.b());
        String str = nc8Var.c;
        if (str == null) {
            str = xo6.N0(nc8Var.b);
        }
        dc8Var.setText(str);
    }

    @Override
    public final vp9 x(ViewGroup viewGroup, int i) {
        dc8 dc8Var = new dc8(viewGroup.getContext());
        dc8Var.setLayoutParams(new hp9(-1, -2));
        return new vp9(dc8Var);
    }
}
