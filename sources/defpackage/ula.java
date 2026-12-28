package defpackage;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public final class ula extends ag9 {
    public final byte a;
    public final rma b;

    public ula(rma rmaVar, byte b) {
        this.a = b;
        this.b = rmaVar;
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        s31 s31Var;
        byte b = this.a;
        rma rmaVar = this.b;
        switch (b) {
            case 0:
                if (i2 != 0) {
                    rmaVar.Q0();
                    rmaVar.k2 = rmaVar.j2;
                }
                n41 n41Var = n41.x;
                if (n41Var != null && (s31Var = n41Var.e) != null && (s31Var.getParent() instanceof View) && ((View) n41.x.e.getParent()).getParent() == rmaVar.v1) {
                    n41.e();
                    return;
                }
                return;
            case 1:
                if (i2 != 0) {
                    rmaVar.Q0();
                    rmaVar.k2 = rmaVar.j2;
                    return;
                }
                return;
            default:
                if (i2 != 0) {
                    rmaVar.Q0();
                    rmaVar.k2 = rmaVar.j2;
                    return;
                }
                return;
        }
    }
}
