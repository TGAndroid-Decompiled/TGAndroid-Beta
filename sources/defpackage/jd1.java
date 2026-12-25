package defpackage;

import android.app.Activity;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.ActionBarLayout;
public final class jd1 extends h01 {
    public final id1 k1;
    public final dx5[] l1;
    public final md1 m1;

    public jd1(Activity activity, dx5[] dx5VarArr, int i, md1 md1Var) {
        super(activity, false);
        this.l1 = dx5VarArr;
        this.m1 = md1Var;
        dx5VarArr[0].setFragmentStack(new ArrayList());
        id1 id1Var = new id1(this, i);
        this.k1 = id1Var;
        id1Var.H = true;
        ((ActionBarLayout) dx5VarArr[0]).b(-1, id1Var);
        ((ActionBarLayout) dx5VarArr[0]).e0();
        ViewGroup view = dx5VarArr[0].getView();
        int i2 = this.v0;
        view.setPadding(i2, 0, i2, 0);
        id1Var.R = md1Var;
        if (md1Var.v0() != null) {
            id1Var.c.setText(md1Var.v0());
        }
        this.b = dx5VarArr[0].getView();
        this.x0 = false;
        setOnDismissListener(new n1(this, (byte) 10));
    }

    @Override
    public final boolean A() {
        return false;
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        this.l1[0] = null;
        this.m1.onDismiss();
    }

    @Override
    public final void onBackPressed() {
        dx5[] dx5VarArr = this.l1;
        dx5 dx5Var = dx5VarArr[0];
        if (dx5Var != null && dx5Var.getFragmentStack().size() > 1) {
            ((ActionBarLayout) dx5VarArr[0]).F();
        } else {
            super.onBackPressed();
        }
    }
}
