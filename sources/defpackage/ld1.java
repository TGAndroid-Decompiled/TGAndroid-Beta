package defpackage;

import android.app.Activity;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.ActionBarLayout;
public final class ld1 extends i01 {
    public final kd1 k1;
    public final hx5[] l1;
    public final od1 m1;

    public ld1(Activity activity, hx5[] hx5VarArr, int i, od1 od1Var) {
        super(activity, false);
        this.l1 = hx5VarArr;
        this.m1 = od1Var;
        hx5VarArr[0].setFragmentStack(new ArrayList());
        kd1 kd1Var = new kd1(this, i);
        this.k1 = kd1Var;
        kd1Var.H = true;
        ((ActionBarLayout) hx5VarArr[0]).b(-1, kd1Var);
        ((ActionBarLayout) hx5VarArr[0]).e0();
        ViewGroup view = hx5VarArr[0].getView();
        int i2 = this.v0;
        view.setPadding(i2, 0, i2, 0);
        kd1Var.R = od1Var;
        if (od1Var.w0() != null) {
            kd1Var.c.setText(od1Var.w0());
        }
        this.b = hx5VarArr[0].getView();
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
        hx5[] hx5VarArr = this.l1;
        hx5 hx5Var = hx5VarArr[0];
        if (hx5Var != null && hx5Var.getFragmentStack().size() > 1) {
            ((ActionBarLayout) hx5VarArr[0]).F();
        } else {
            super.onBackPressed();
        }
    }
}
