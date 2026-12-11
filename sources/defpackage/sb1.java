package defpackage;

import android.app.Activity;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.ActionBarLayout;
public final class sb1 extends vy0 {
    public final rb1 h1;
    public final iq5[] i1;
    public final vb1 j1;

    public sb1(Activity activity, iq5[] iq5VarArr, int i, vb1 vb1Var) {
        super(activity, false);
        this.i1 = iq5VarArr;
        this.j1 = vb1Var;
        iq5VarArr[0].setFragmentStack(new ArrayList());
        rb1 rb1Var = new rb1(this, i);
        this.h1 = rb1Var;
        rb1Var.E = true;
        ((ActionBarLayout) iq5VarArr[0]).b(-1, rb1Var);
        ((ActionBarLayout) iq5VarArr[0]).d0();
        ViewGroup view = iq5VarArr[0].getView();
        int i2 = this.s0;
        view.setPadding(i2, 0, i2, 0);
        rb1Var.O = vb1Var;
        if (vb1Var.d0() != null) {
            rb1Var.c.setText(vb1Var.d0());
        }
        this.b = iq5VarArr[0].getView();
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
        iq5[] iq5VarArr = this.i1;
        iq5 iq5Var = iq5VarArr[0];
        if (iq5Var != null && iq5Var.getFragmentStack().size() > 1) {
            ((ActionBarLayout) iq5VarArr[0]).F();
        } else {
            super.onBackPressed();
        }
    }
}
