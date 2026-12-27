package defpackage;

import android.view.View;
import java.util.ArrayList;
public final class gp1 implements View.OnClickListener {
    public final byte a;
    public final rx1 b;
    public final ArrayList c;

    public gp1(rx1 rx1Var, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = rx1Var;
        this.c = arrayList;
    }

    @Override
    public final void onClick(View view) {
        switch (this.a) {
            case 0:
                rx1 rx1Var = this.b;
                if (rx1Var.getParentActivity() != null && rx1Var.getParentActivity() != null) {
                    new i54(rx1Var, rx1Var.getParentActivity(), rx1Var.Na, this.c).show();
                    rx1Var.T5(true);
                    return;
                }
                return;
            default:
                rx1 rx1Var2 = this.b;
                qs1 qs1Var = new qs1(rx1Var2, rx1Var2, rx1Var2.getParentActivity(), rx1Var2.Na, this.c);
                boolean g8 = rx1Var2.g8();
                qs1Var.j0 = g8;
                qs1Var.h = g8;
                qs1Var.q0 = false;
                rx1Var2.T5(false);
                rx1Var2.showDialog(qs1Var);
                return;
        }
    }
}
