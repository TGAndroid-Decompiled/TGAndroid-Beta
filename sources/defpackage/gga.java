package defpackage;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public final class gga extends na9 {
    public final byte a;
    public final dha b;

    public gga(dha dhaVar, byte b) {
        this.a = b;
        this.b = dhaVar;
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        z21 z21Var;
        byte b = this.a;
        dha dhaVar = this.b;
        switch (b) {
            case 0:
                if (i2 != 0) {
                    dhaVar.V0();
                    dhaVar.l2 = dhaVar.k2;
                }
                v31 v31Var = v31.x;
                if (v31Var != null && (z21Var = v31Var.e) != null && (z21Var.getParent() instanceof View) && ((View) v31.x.e.getParent()).getParent() == dhaVar.w1) {
                    v31.e();
                    return;
                }
                return;
            case 1:
                if (i2 != 0) {
                    dhaVar.V0();
                    dhaVar.l2 = dhaVar.k2;
                    return;
                }
                return;
            default:
                if (i2 != 0) {
                    dhaVar.V0();
                    dhaVar.l2 = dhaVar.k2;
                    return;
                }
                return;
        }
    }
}
