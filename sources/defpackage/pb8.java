package defpackage;

import android.view.ViewGroup;
public final class pb8 extends tn9 {
    @Override
    public final boolean D(vo9 vo9Var) {
        return true;
    }

    @Override
    public final int b() {
        return ob8.a().size();
    }

    @Override
    public final void t(vo9 vo9Var, int i) {
        eb8 eb8Var = (eb8) vo9Var.a;
        ob8 ob8Var = (ob8) ob8.a().get(i);
        eb8Var.getClass();
        eb8Var.setTypeface(ob8Var.b());
        String str = ob8Var.c;
        if (str == null) {
            str = uo6.N0(ob8Var.b);
        }
        eb8Var.setText(str);
    }

    @Override
    public final vo9 x(ViewGroup viewGroup, int i) {
        eb8 eb8Var = new eb8(viewGroup.getContext());
        eb8Var.setLayoutParams(new ho9(-1, -2));
        return new vo9(eb8Var);
    }
}
