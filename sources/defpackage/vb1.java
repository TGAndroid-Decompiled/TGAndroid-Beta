package defpackage;

import android.app.Activity;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.ActionBarLayout;
public final class vb1 extends vy0 {
    public final ub1 h1;
    public final gr5[] i1;
    public final yb1 j1;

    public vb1(Activity activity, gr5[] gr5VarArr, int i, yb1 yb1Var) {
        super(activity, false);
        this.i1 = gr5VarArr;
        this.j1 = yb1Var;
        gr5VarArr[0].setFragmentStack(new ArrayList());
        ub1 ub1Var = new ub1(this, i);
        this.h1 = ub1Var;
        ub1Var.E = true;
        ((ActionBarLayout) gr5VarArr[0]).b(-1, ub1Var);
        ((ActionBarLayout) gr5VarArr[0]).d0();
        ViewGroup view = gr5VarArr[0].getView();
        int i2 = this.s0;
        view.setPadding(i2, 0, i2, 0);
        ub1Var.O = yb1Var;
        if (yb1Var.c1() != null) {
            ub1Var.c.setText(yb1Var.c1());
        }
        this.b = gr5VarArr[0].getView();
        this.u0 = false;
        setOnDismissListener(new o1(this, (byte) 10));
    }

    @Override
    public final boolean A() {
        return false;
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        this.i1[0] = null;
        this.j1.onDismiss();
    }

    @Override
    public final void onBackPressed() {
        gr5[] gr5VarArr = this.i1;
        gr5 gr5Var = gr5VarArr[0];
        if (gr5Var != null && gr5Var.getFragmentStack().size() > 1) {
            ((ActionBarLayout) gr5VarArr[0]).E();
        } else {
            super.onBackPressed();
        }
    }
}
