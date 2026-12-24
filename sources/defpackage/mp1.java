package defpackage;

import android.view.View;
import java.util.ArrayList;
public final class mp1 implements View.OnClickListener {
    public final byte a;
    public final yx1 b;
    public final ArrayList c;

    public mp1(yx1 yx1Var, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = yx1Var;
        this.c = arrayList;
    }

    @Override
    public final void onClick(View view) {
        switch (this.a) {
            case 0:
                yx1 yx1Var = this.b;
                if (yx1Var.getParentActivity() != null && yx1Var.getParentActivity() != null) {
                    new o54(yx1Var, yx1Var.getParentActivity(), yx1Var.Ma, this.c).show();
                    yx1Var.S5(true);
                    return;
                }
                return;
            default:
                yx1 yx1Var2 = this.b;
                ws1 ws1Var = new ws1(yx1Var2, yx1Var2, yx1Var2.getParentActivity(), yx1Var2.Ma, this.c);
                boolean c8 = yx1Var2.c8();
                ws1Var.j0 = c8;
                ws1Var.h = c8;
                ws1Var.q0 = false;
                yx1Var2.S5(false);
                yx1Var2.showDialog(ws1Var);
                return;
        }
    }
}
