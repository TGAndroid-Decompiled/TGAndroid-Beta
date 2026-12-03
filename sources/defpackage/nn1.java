package defpackage;

import android.view.View;
import java.util.ArrayList;
public final class nn1 implements View.OnClickListener {
    public final byte a;
    public final cw1 b;
    public final ArrayList c;

    public nn1(cw1 cw1Var, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = cw1Var;
        this.c = arrayList;
    }

    @Override
    public final void onClick(View view) {
        switch (this.a) {
            case 0:
                cw1 cw1Var = this.b;
                if (cw1Var.getParentActivity() != null && cw1Var.getParentActivity() != null) {
                    new p04(cw1Var, cw1Var.getParentActivity(), cw1Var.Da, this.c).show();
                    cw1Var.M5(true);
                    return;
                }
                return;
            default:
                cw1 cw1Var2 = this.b;
                uq1 uq1Var = new uq1(cw1Var2, cw1Var2, cw1Var2.getParentActivity(), cw1Var2.Da, this.c);
                boolean X7 = cw1Var2.X7();
                uq1Var.g0 = X7;
                uq1Var.h = X7;
                uq1Var.n0 = false;
                cw1Var2.M5(false);
                cw1Var2.showDialog(uq1Var);
                return;
        }
    }
}
