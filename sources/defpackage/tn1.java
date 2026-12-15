package defpackage;

import android.view.View;
import java.util.ArrayList;
public final class tn1 implements View.OnClickListener {
    public final byte a;
    public final gw1 b;
    public final ArrayList c;

    public tn1(gw1 gw1Var, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = gw1Var;
        this.c = arrayList;
    }

    @Override
    public final void onClick(View view) {
        switch (this.a) {
            case 0:
                gw1 gw1Var = this.b;
                if (gw1Var.getParentActivity() != null && gw1Var.getParentActivity() != null) {
                    new m14(gw1Var, gw1Var.getParentActivity(), gw1Var.Ga, this.c).show();
                    gw1Var.L5(true);
                    return;
                }
                return;
            default:
                gw1 gw1Var2 = this.b;
                ar1 ar1Var = new ar1(gw1Var2, gw1Var2, gw1Var2.getParentActivity(), gw1Var2.Ga, this.c);
                boolean U7 = gw1Var2.U7();
                ar1Var.g0 = U7;
                ar1Var.h = U7;
                ar1Var.n0 = false;
                gw1Var2.L5(false);
                gw1Var2.showDialog(ar1Var);
                return;
        }
    }
}
