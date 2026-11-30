package defpackage;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public final class aga extends da9 {
    public final byte a;
    public final xga b;

    public aga(xga xgaVar, byte b) {
        this.a = b;
        this.b = xgaVar;
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        a21 a21Var;
        byte b = this.a;
        xga xgaVar = this.b;
        switch (b) {
            case 0:
                if (i2 != 0) {
                    xgaVar.V0();
                    xgaVar.l2 = xgaVar.k2;
                }
                w21 w21Var = w21.x;
                if (w21Var != null && (a21Var = w21Var.e) != null && (a21Var.getParent() instanceof View) && ((View) w21.x.e.getParent()).getParent() == xgaVar.w1) {
                    w21.e();
                    return;
                }
                return;
            case 1:
                if (i2 != 0) {
                    xgaVar.V0();
                    xgaVar.l2 = xgaVar.k2;
                    return;
                }
                return;
            default:
                if (i2 != 0) {
                    xgaVar.V0();
                    xgaVar.l2 = xgaVar.k2;
                    return;
                }
                return;
        }
    }
}
