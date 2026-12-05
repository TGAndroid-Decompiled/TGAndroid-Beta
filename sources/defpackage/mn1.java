package defpackage;

import android.view.View;
import java.util.ArrayList;
public final class mn1 implements View.OnClickListener {
    public final byte a;
    public final bw1 b;
    public final ArrayList c;

    public mn1(bw1 bw1Var, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = bw1Var;
        this.c = arrayList;
    }

    @Override
    public final void onClick(View view) {
        switch (this.a) {
            case 0:
                bw1 bw1Var = this.b;
                if (bw1Var.getParentActivity() != null && bw1Var.getParentActivity() != null) {
                    new p04(bw1Var, bw1Var.getParentActivity(), bw1Var.Da, this.c).show();
                    bw1Var.M5(true);
                    return;
                }
                return;
            default:
                bw1 bw1Var2 = this.b;
                tq1 tq1Var = new tq1(bw1Var2, bw1Var2, bw1Var2.getParentActivity(), bw1Var2.Da, this.c);
                boolean X7 = bw1Var2.X7();
                tq1Var.g0 = X7;
                tq1Var.h = X7;
                tq1Var.n0 = false;
                bw1Var2.M5(false);
                bw1Var2.showDialog(tq1Var);
                return;
        }
    }
}
