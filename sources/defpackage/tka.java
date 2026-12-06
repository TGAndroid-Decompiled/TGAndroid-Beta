package defpackage;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public final class tka extends ue9 {
    public final byte a;
    public final qla b;

    public tka(qla qlaVar, byte b) {
        this.a = b;
        this.b = qlaVar;
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        d31 d31Var;
        byte b = this.a;
        qla qlaVar = this.b;
        switch (b) {
            case 0:
                if (i2 != 0) {
                    qlaVar.P0();
                    qlaVar.h2 = qlaVar.g2;
                }
                z31 z31Var = z31.x;
                if (z31Var != null && (d31Var = z31Var.e) != null && (d31Var.getParent() instanceof View) && ((View) z31.x.e.getParent()).getParent() == qlaVar.s1) {
                    z31.e();
                    return;
                }
                return;
            case 1:
                if (i2 != 0) {
                    qlaVar.P0();
                    qlaVar.h2 = qlaVar.g2;
                    return;
                }
                return;
            default:
                if (i2 != 0) {
                    qlaVar.P0();
                    qlaVar.h2 = qlaVar.g2;
                    return;
                }
                return;
        }
    }
}
