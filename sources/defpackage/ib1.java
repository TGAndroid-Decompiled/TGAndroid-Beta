package defpackage;

import android.app.Activity;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.ActionBarLayout;
public final class ib1 extends ly0 {
    public final hb1 h1;
    public final so5[] i1;
    public final lb1 j1;

    public ib1(Activity activity, so5[] so5VarArr, int i, lb1 lb1Var) {
        super(activity, false);
        this.i1 = so5VarArr;
        this.j1 = lb1Var;
        so5VarArr[0].setFragmentStack(new ArrayList());
        hb1 hb1Var = new hb1(this, i);
        this.h1 = hb1Var;
        hb1Var.E = true;
        ((ActionBarLayout) so5VarArr[0]).b(-1, hb1Var);
        ((ActionBarLayout) so5VarArr[0]).e0();
        ViewGroup view = so5VarArr[0].getView();
        int i2 = this.s0;
        view.setPadding(i2, 0, i2, 0);
        hb1Var.O = lb1Var;
        if (lb1Var.V() != null) {
            hb1Var.c.setText(lb1Var.V());
        }
        this.b = so5VarArr[0].getView();
        this.u0 = false;
        setOnDismissListener(new o1(this, (byte) 10));
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        this.i1[0] = null;
        this.j1.onDismiss();
    }

    @Override
    public final void onBackPressed() {
        so5[] so5VarArr = this.i1;
        so5 so5Var = so5VarArr[0];
        if (so5Var != null && so5Var.getFragmentStack().size() > 1) {
            ((ActionBarLayout) so5VarArr[0]).G();
        } else {
            super.onBackPressed();
        }
    }

    @Override
    public final boolean z() {
        return false;
    }
}
