package defpackage;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public final class pla extends yf9 {
    public final byte a;
    public final nma b;

    public pla(nma nmaVar, byte b) {
        this.a = b;
        this.b = nmaVar;
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        i31 i31Var;
        byte b = this.a;
        nma nmaVar = this.b;
        switch (b) {
            case 0:
                if (i2 != 0) {
                    nmaVar.P0();
                    nmaVar.h2 = nmaVar.g2;
                }
                e41 e41Var = e41.x;
                if (e41Var != null && (i31Var = e41Var.e) != null && (i31Var.getParent() instanceof View) && ((View) e41.x.e.getParent()).getParent() == nmaVar.s1) {
                    e41.e();
                    return;
                }
                return;
            case 1:
                if (i2 != 0) {
                    nmaVar.P0();
                    nmaVar.h2 = nmaVar.g2;
                    return;
                }
                return;
            default:
                if (i2 != 0) {
                    nmaVar.P0();
                    nmaVar.h2 = nmaVar.g2;
                    return;
                }
                return;
        }
    }
}
