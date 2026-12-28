package defpackage;

import android.view.View;
import java.util.ArrayList;
public final class vn1 implements View.OnClickListener {
    public final byte a;
    public final yv1 b;
    public final ArrayList c;

    public vn1(yv1 yv1Var, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = yv1Var;
        this.c = arrayList;
    }

    @Override
    public final void onClick(View view) {
        switch (this.a) {
            case 0:
                yv1 yv1Var = this.b;
                if (yv1Var.getParentActivity() != null && yv1Var.getParentActivity() != null) {
                    new e24(yv1Var, yv1Var.getParentActivity(), yv1Var.Na, this.c).show();
                    yv1Var.T5(true);
                    return;
                }
                return;
            default:
                yv1 yv1Var2 = this.b;
                zq1 zq1Var = new zq1(yv1Var2, yv1Var2, yv1Var2.getParentActivity(), yv1Var2.Na, this.c, (byte) 1);
                boolean g8 = yv1Var2.g8();
                zq1Var.j0 = g8;
                zq1Var.h = g8;
                zq1Var.q0 = false;
                yv1Var2.T5(false);
                yv1Var2.showDialog(zq1Var);
                return;
        }
    }
}
