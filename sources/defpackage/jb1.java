package defpackage;

import android.app.Activity;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.ActionBarLayout;
public final class jb1 extends my0 {
    public final ib1 l1;
    public final qm5[] m1;
    public final mb1 n1;

    public jb1(Activity activity, qm5[] qm5VarArr, int i, mb1 mb1Var) {
        super(activity, false);
        this.m1 = qm5VarArr;
        this.n1 = mb1Var;
        qm5VarArr[0].setFragmentStack(new ArrayList());
        ib1 ib1Var = new ib1(this, i);
        this.l1 = ib1Var;
        ib1Var.E = true;
        ((ActionBarLayout) qm5VarArr[0]).b(-1, ib1Var);
        ((ActionBarLayout) qm5VarArr[0]).e0();
        ViewGroup view = qm5VarArr[0].getView();
        int i2 = this.u0;
        view.setPadding(i2, 0, i2, 0);
        ib1Var.O = mb1Var;
        if (mb1Var.e0() != null) {
            ib1Var.c.setText(mb1Var.e0());
        }
        this.b = qm5VarArr[0].getView();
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
        qm5[] qm5VarArr = this.m1;
        qm5 qm5Var = qm5VarArr[0];
        if (qm5Var != null && qm5Var.getFragmentStack().size() > 1) {
            ((ActionBarLayout) qm5VarArr[0]).G();
        } else {
            super.onBackPressed();
        }
    }
}
