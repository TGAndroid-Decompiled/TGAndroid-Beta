package defpackage;

import android.app.Activity;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.ActionBarLayout;
public final class sb1 extends vy0 {
    public final rb1 h1;
    public final jq5[] i1;
    public final vb1 j1;

    public sb1(Activity activity, jq5[] jq5VarArr, int i, vb1 vb1Var) {
        super(activity, false);
        this.i1 = jq5VarArr;
        this.j1 = vb1Var;
        jq5VarArr[0].setFragmentStack(new ArrayList());
        rb1 rb1Var = new rb1(this, i);
        this.h1 = rb1Var;
        rb1Var.E = true;
        ((ActionBarLayout) jq5VarArr[0]).b(-1, rb1Var);
        ((ActionBarLayout) jq5VarArr[0]).e0();
        ViewGroup view = jq5VarArr[0].getView();
        int i2 = this.s0;
        view.setPadding(i2, 0, i2, 0);
        rb1Var.O = vb1Var;
        if (vb1Var.c0() != null) {
            rb1Var.c.setText(vb1Var.c0());
        }
        this.b = jq5VarArr[0].getView();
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
        jq5[] jq5VarArr = this.i1;
        jq5 jq5Var = jq5VarArr[0];
        if (jq5Var != null && jq5Var.getFragmentStack().size() > 1) {
            ((ActionBarLayout) jq5VarArr[0]).G();
        } else {
            super.onBackPressed();
        }
    }
}
