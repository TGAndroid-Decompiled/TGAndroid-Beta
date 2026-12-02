package defpackage;

import android.app.Activity;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.ActionBarLayout;
public final class hb1 extends ky0 {
    public final gb1 h1;
    public final ro5[] i1;
    public final kb1 j1;

    public hb1(Activity activity, ro5[] ro5VarArr, int i, kb1 kb1Var) {
        super(activity, false);
        this.i1 = ro5VarArr;
        this.j1 = kb1Var;
        ro5VarArr[0].setFragmentStack(new ArrayList());
        gb1 gb1Var = new gb1(this, i);
        this.h1 = gb1Var;
        gb1Var.E = true;
        ((ActionBarLayout) ro5VarArr[0]).b(-1, gb1Var);
        ((ActionBarLayout) ro5VarArr[0]).e0();
        ViewGroup view = ro5VarArr[0].getView();
        int i2 = this.s0;
        view.setPadding(i2, 0, i2, 0);
        gb1Var.O = kb1Var;
        if (kb1Var.V() != null) {
            gb1Var.c.setText(kb1Var.V());
        }
        this.b = ro5VarArr[0].getView();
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
        ro5[] ro5VarArr = this.i1;
        ro5 ro5Var = ro5VarArr[0];
        if (ro5Var != null && ro5Var.getFragmentStack().size() > 1) {
            ((ActionBarLayout) ro5VarArr[0]).G();
        } else {
            super.onBackPressed();
        }
    }

    @Override
    public final boolean z() {
        return false;
    }
}
