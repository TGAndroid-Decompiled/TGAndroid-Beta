package defpackage;

import android.app.Activity;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.ActionBarLayout;
public final class vb1 extends vy0 {
    public final ub1 h1;
    public final ir5[] i1;
    public final yb1 j1;

    public vb1(Activity activity, ir5[] ir5VarArr, int i, yb1 yb1Var) {
        super(activity, false);
        this.i1 = ir5VarArr;
        this.j1 = yb1Var;
        ir5VarArr[0].setFragmentStack(new ArrayList());
        ub1 ub1Var = new ub1(this, i);
        this.h1 = ub1Var;
        ub1Var.E = true;
        ((ActionBarLayout) ir5VarArr[0]).b(-1, ub1Var);
        ((ActionBarLayout) ir5VarArr[0]).d0();
        ViewGroup view = ir5VarArr[0].getView();
        int i2 = this.s0;
        view.setPadding(i2, 0, i2, 0);
        ub1Var.O = yb1Var;
        if (yb1Var.c1() != null) {
            ub1Var.c.setText(yb1Var.c1());
        }
        this.b = ir5VarArr[0].getView();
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
        ir5[] ir5VarArr = this.i1;
        ir5 ir5Var = ir5VarArr[0];
        if (ir5Var != null && ir5Var.getFragmentStack().size() > 1) {
            ((ActionBarLayout) ir5VarArr[0]).E();
        } else {
            super.onBackPressed();
        }
    }
}
