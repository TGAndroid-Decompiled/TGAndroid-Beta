package defpackage;

import android.app.Activity;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.ActionBarLayout;
public final class va1 extends yx0 {
    public final ua1 h1;
    public final wn5[] i1;
    public final ya1 j1;

    public va1(Activity activity, wn5[] wn5VarArr, int i, ya1 ya1Var) {
        super(activity, false);
        this.i1 = wn5VarArr;
        this.j1 = ya1Var;
        wn5VarArr[0].setFragmentStack(new ArrayList());
        ua1 ua1Var = new ua1(this, i);
        this.h1 = ua1Var;
        ua1Var.E = true;
        ((ActionBarLayout) wn5VarArr[0]).b(-1, ua1Var);
        ((ActionBarLayout) wn5VarArr[0]).e0();
        ViewGroup view = wn5VarArr[0].getView();
        int i2 = this.s0;
        view.setPadding(i2, 0, i2, 0);
        ua1Var.O = ya1Var;
        if (ya1Var.V() != null) {
            ua1Var.c.setText(ya1Var.V());
        }
        this.b = wn5VarArr[0].getView();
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
        wn5[] wn5VarArr = this.i1;
        wn5 wn5Var = wn5VarArr[0];
        if (wn5Var != null && wn5Var.getFragmentStack().size() > 1) {
            ((ActionBarLayout) wn5VarArr[0]).G();
        } else {
            super.onBackPressed();
        }
    }
}
