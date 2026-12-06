package defpackage;

import android.view.View;
import java.util.ArrayList;
public final class sn1 implements View.OnClickListener {
    public final byte a;
    public final gw1 b;
    public final ArrayList c;

    public sn1(gw1 gw1Var, ArrayList arrayList, byte b) {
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
                    new t04(gw1Var, gw1Var.getParentActivity(), gw1Var.Da, this.c).show();
                    gw1Var.M5(true);
                    return;
                }
                return;
            default:
                gw1 gw1Var2 = this.b;
                zq1 zq1Var = new zq1(gw1Var2, gw1Var2, gw1Var2.getParentActivity(), gw1Var2.Da, this.c);
                boolean X7 = gw1Var2.X7();
                zq1Var.g0 = X7;
                zq1Var.h = X7;
                zq1Var.n0 = false;
                gw1Var2.M5(false);
                gw1Var2.showDialog(zq1Var);
                return;
        }
    }
}
