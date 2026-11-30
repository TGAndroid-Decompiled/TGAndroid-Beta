package defpackage;

import android.view.View;
import android.widget.FrameLayout;
public final class o68 implements qu7, fd {
    public final byte a;
    public final n78 b;

    public o68(n78 n78Var, byte b) {
        this.a = b;
        this.b = n78Var;
    }

    @Override
    public final a7d O(View view, a7d a7dVar) {
        os5 I0 = hl.I0(a7dVar, false);
        n78 n78Var = this.b;
        n78Var.c0 = I0;
        w68 w68Var = n78Var.h.b;
        int i = I0.a;
        int paddingTop = w68Var.getPaddingTop();
        os5 os5Var = n78Var.c0;
        w68Var.setPadding(i, paddingTop, os5Var.c, hl.M(72.0f) + os5Var.d);
        w68 w68Var2 = n78Var.n.b;
        int i2 = n78Var.c0.a;
        int paddingTop2 = w68Var2.getPaddingTop();
        os5 os5Var2 = n78Var.c0;
        w68Var2.setPadding(i2, paddingTop2, os5Var2.c, hl.M(72.0f) + os5Var2.d);
        FrameLayout frameLayout = n78Var.Q;
        os5 os5Var3 = n78Var.c0;
        frameLayout.setPadding(os5Var3.a, 0, os5Var3.c, os5Var3.d);
        return a7d.b;
    }

    @Override
    public final void u(id idVar, int i) {
        byte b = this.a;
        n78 n78Var = this.b;
        switch (b) {
            case 1:
                n78Var.finishFragment();
                return;
            default:
                n78Var.A0();
                return;
        }
    }
}
