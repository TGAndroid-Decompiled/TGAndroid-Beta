package defpackage;

import android.view.View;
import java.util.ArrayList;
public final class ln1 implements View.OnClickListener {
    public final byte a;
    public final zv1 b;
    public final ArrayList c;

    public ln1(zv1 zv1Var, ArrayList arrayList, byte b) {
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
                    new qz3(zv1Var, zv1Var.getParentActivity(), zv1Var.Ca, this.c).show();
                    zv1Var.M5(true);
                    return;
                }
                return;
            default:
                zv1 zv1Var2 = this.b;
                sq1 sq1Var = new sq1(zv1Var2, zv1Var2, zv1Var2.getParentActivity(), zv1Var2.Ca, this.c);
                boolean Y7 = zv1Var2.Y7();
                sq1Var.i0 = Y7;
                sq1Var.n = Y7;
                sq1Var.p0 = false;
                zv1Var2.M5(false);
                zv1Var2.showDialog(sq1Var);
                return;
        }
    }
}
