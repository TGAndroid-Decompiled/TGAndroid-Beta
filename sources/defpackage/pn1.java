package defpackage;

import android.view.View;
import java.util.ArrayList;
public final class pn1 implements View.OnClickListener {
    public final byte a;
    public final zv1 b;
    public final ArrayList c;

    public pn1(zv1 zv1Var, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = zv1Var;
        this.c = arrayList;
    }

    @Override
    public final void onClick(View view) {
        switch (this.a) {
            case 0:
                zv1 zv1Var = this.b;
                if (zv1Var.getParentActivity() != null && zv1Var.getParentActivity() != null) {
                    new l14(zv1Var, zv1Var.getParentActivity(), zv1Var.Ia, this.c).show();
                    zv1Var.L5(true);
                    return;
                }
                return;
            default:
                zv1 zv1Var2 = this.b;
                yq1 yq1Var = new yq1(zv1Var2, zv1Var2, zv1Var2.getParentActivity(), zv1Var2.Ia, this.c);
                boolean V7 = zv1Var2.V7();
                yq1Var.g0 = V7;
                yq1Var.h = V7;
                yq1Var.n0 = false;
                zv1Var2.L5(false);
                zv1Var2.showDialog(yq1Var);
                return;
        }
    }
}
