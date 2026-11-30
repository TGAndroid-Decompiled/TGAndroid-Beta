package defpackage;

import android.app.Activity;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.ActionBarLayout;
public final class ja1 extends nx0 {
    public final ia1 l1;
    public final zm5[] m1;
    public final ma1 n1;

    public ja1(Activity activity, zm5[] zm5VarArr, int i, ma1 ma1Var) {
        super(activity, false);
        this.m1 = zm5VarArr;
        this.n1 = ma1Var;
        zm5VarArr[0].setFragmentStack(new ArrayList());
        ia1 ia1Var = new ia1(this, i);
        this.l1 = ia1Var;
        ia1Var.E = true;
        ((ActionBarLayout) zm5VarArr[0]).b(-1, ia1Var);
        ((ActionBarLayout) zm5VarArr[0]).e0();
        ViewGroup view = zm5VarArr[0].getView();
        int i2 = this.u0;
        view.setPadding(i2, 0, i2, 0);
        ia1Var.O = ma1Var;
        if (ma1Var.e0() != null) {
            ia1Var.c.setText(ma1Var.e0());
        }
        this.b = zm5VarArr[0].getView();
        this.w0 = false;
        setOnDismissListener(new o1(this, (byte) 10));
    }

    @Override
    public final boolean D() {
        return false;
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        this.m1[0] = null;
        this.n1.onDismiss();
    }

    @Override
    public final void onBackPressed() {
        zm5[] zm5VarArr = this.m1;
        zm5 zm5Var = zm5VarArr[0];
        if (zm5Var != null && zm5Var.getFragmentStack().size() > 1) {
            ((ActionBarLayout) zm5VarArr[0]).G();
        } else {
            super.onBackPressed();
        }
    }
}
