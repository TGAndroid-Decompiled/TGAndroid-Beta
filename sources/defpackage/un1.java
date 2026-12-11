package defpackage;

import android.view.View;
import java.util.ArrayList;
public final class un1 implements View.OnClickListener {
    public final byte a;
    public final hw1 b;
    public final ArrayList c;

    public un1(hw1 hw1Var, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = hw1Var;
        this.c = arrayList;
    }

    @Override
    public final void onClick(View view) {
        switch (this.a) {
            case 0:
                hw1 hw1Var = this.b;
                if (hw1Var.getParentActivity() != null && hw1Var.getParentActivity() != null) {
                    new w04(hw1Var, hw1Var.getParentActivity(), hw1Var.Ha, this.c).show();
                    hw1Var.N5(true);
                    return;
                }
                return;
            default:
                hw1 hw1Var2 = this.b;
                cr1 cr1Var = new cr1(hw1Var2, hw1Var2, hw1Var2.getParentActivity(), hw1Var2.Ha, this.c);
                boolean Y7 = hw1Var2.Y7();
                cr1Var.g0 = Y7;
                cr1Var.h = Y7;
                cr1Var.n0 = false;
                hw1Var2.N5(false);
                hw1Var2.showDialog(cr1Var);
                return;
        }
    }
}
