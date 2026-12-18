package defpackage;

import android.app.Activity;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.ActionBarLayout;
public final class mc1 extends jz0 {
    public final lc1 k1;
    public final aw5[] l1;
    public final pc1 m1;

    public mc1(Activity activity, aw5[] aw5VarArr, int i, pc1 pc1Var) {
        super(activity, false);
        this.l1 = aw5VarArr;
        this.m1 = pc1Var;
        aw5VarArr[0].setFragmentStack(new ArrayList());
        lc1 lc1Var = new lc1(this, i);
        this.k1 = lc1Var;
        lc1Var.H = true;
        ((ActionBarLayout) aw5VarArr[0]).b(-1, lc1Var);
        ((ActionBarLayout) aw5VarArr[0]).d0();
        ViewGroup view = aw5VarArr[0].getView();
        int i2 = this.v0;
        view.setPadding(i2, 0, i2, 0);
        lc1Var.R = pc1Var;
        if (pc1Var.O0() != null) {
            lc1Var.c.setText(pc1Var.O0());
        }
        this.b = aw5VarArr[0].getView();
        this.x0 = false;
        setOnDismissListener(new n1(this, (byte) 10));
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        this.l1[0] = null;
        this.m1.onDismiss();
    }

    @Override
    public final void onBackPressed() {
        aw5[] aw5VarArr = this.l1;
        aw5 aw5Var = aw5VarArr[0];
        if (aw5Var != null && aw5Var.getFragmentStack().size() > 1) {
            ((ActionBarLayout) aw5VarArr[0]).E();
        } else {
            super.onBackPressed();
        }
    }

    @Override
    public final boolean z() {
        return false;
    }
}
