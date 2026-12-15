package defpackage;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public final class vma extends ug9 {
    public final byte a;
    public final tna b;

    public vma(tna tnaVar, byte b) {
        this.a = b;
        this.b = tnaVar;
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        i31 i31Var;
        byte b = this.a;
        tna tnaVar = this.b;
        switch (b) {
            case 0:
                if (i2 != 0) {
                    tnaVar.P0();
                    tnaVar.h2 = tnaVar.g2;
                }
                e41 e41Var = e41.x;
                if (e41Var != null && (i31Var = e41Var.e) != null && (i31Var.getParent() instanceof View) && ((View) e41.x.e.getParent()).getParent() == tnaVar.s1) {
                    e41.e();
                    return;
                }
                return;
            case 1:
                if (i2 != 0) {
                    tnaVar.P0();
                    tnaVar.h2 = tnaVar.g2;
                    return;
                }
                return;
            default:
                if (i2 != 0) {
                    tnaVar.P0();
                    tnaVar.h2 = tnaVar.g2;
                    return;
                }
                return;
        }
    }
}
