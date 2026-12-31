package defpackage;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public final class fha extends hc9 {
    public final byte a;
    public final bia b;

    public fha(bia biaVar, byte b) {
        this.a = b;
        this.b = biaVar;
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        h31 h31Var;
        byte b = this.a;
        bia biaVar = this.b;
        switch (b) {
            case 0:
                if (i2 != 0) {
                    biaVar.Q0();
                    biaVar.k2 = biaVar.j2;
                }
                c41 c41Var = c41.x;
                if (c41Var != null && (h31Var = c41Var.e) != null && (h31Var.getParent() instanceof View) && ((View) c41.x.e.getParent()).getParent() == biaVar.v1) {
                    c41.e();
                    return;
                }
                return;
            case 1:
                if (i2 != 0) {
                    biaVar.Q0();
                    biaVar.k2 = biaVar.j2;
                    return;
                }
                return;
            default:
                if (i2 != 0) {
                    biaVar.Q0();
                    biaVar.k2 = biaVar.j2;
                    return;
                }
                return;
        }
    }
}
