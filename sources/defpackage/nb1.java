package defpackage;

import android.app.Activity;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.ActionBarLayout;
public final class nb1 extends qy0 {
    public final mb1 h1;
    public final fp5[] i1;
    public final qb1 j1;

    public nb1(Activity activity, fp5[] fp5VarArr, int i, qb1 qb1Var) {
        super(activity, false);
        this.i1 = fp5VarArr;
        this.j1 = qb1Var;
        fp5VarArr[0].setFragmentStack(new ArrayList());
        mb1 mb1Var = new mb1(this, i);
        this.h1 = mb1Var;
        mb1Var.E = true;
        ((ActionBarLayout) fp5VarArr[0]).b(-1, mb1Var);
        ((ActionBarLayout) fp5VarArr[0]).e0();
        ViewGroup view = fp5VarArr[0].getView();
        int i2 = this.s0;
        view.setPadding(i2, 0, i2, 0);
        mb1Var.O = qb1Var;
        if (qb1Var.c0() != null) {
            mb1Var.c.setText(qb1Var.c0());
        }
        this.b = fp5VarArr[0].getView();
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
        fp5[] fp5VarArr = this.i1;
        fp5 fp5Var = fp5VarArr[0];
        if (fp5Var != null && fp5Var.getFragmentStack().size() > 1) {
            ((ActionBarLayout) fp5VarArr[0]).G();
        } else {
            super.onBackPressed();
        }
    }
}
