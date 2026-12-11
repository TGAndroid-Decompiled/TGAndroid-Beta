package defpackage;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public final class ila extends pf9 {
    public final byte a;
    public final gma b;

    public ila(gma gmaVar, byte b) {
        this.a = b;
        this.b = gmaVar;
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        i31 i31Var;
        byte b = this.a;
        gma gmaVar = this.b;
        switch (b) {
            case 0:
                if (i2 != 0) {
                    gmaVar.P0();
                    gmaVar.h2 = gmaVar.g2;
                }
                e41 e41Var = e41.x;
                if (e41Var != null && (i31Var = e41Var.e) != null && (i31Var.getParent() instanceof View) && ((View) e41.x.e.getParent()).getParent() == gmaVar.s1) {
                    e41.e();
                    return;
                }
                return;
            case 1:
                if (i2 != 0) {
                    gmaVar.P0();
                    gmaVar.h2 = gmaVar.g2;
                    return;
                }
                return;
            default:
                if (i2 != 0) {
                    gmaVar.P0();
                    gmaVar.h2 = gmaVar.g2;
                    return;
                }
                return;
        }
    }
}
