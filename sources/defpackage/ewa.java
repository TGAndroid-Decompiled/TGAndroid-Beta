package defpackage;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public final class ewa extends fp9 {
    public final byte a;
    public final bxa b;

    public ewa(bxa bxaVar, byte b) {
        this.a = b;
        this.b = bxaVar;
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        u41 u41Var;
        byte b = this.a;
        bxa bxaVar = this.b;
        switch (b) {
            case 0:
                if (i2 != 0) {
                    bxaVar.Q0();
                    bxaVar.k2 = bxaVar.j2;
                }
                q51 q51Var = q51.x;
                if (q51Var != null && (u41Var = q51Var.e) != null && (u41Var.getParent() instanceof View) && ((View) q51.x.e.getParent()).getParent() == bxaVar.v1) {
                    q51.e();
                    return;
                }
                return;
            case 1:
                if (i2 != 0) {
                    bxaVar.Q0();
                    bxaVar.k2 = bxaVar.j2;
                    return;
                }
                return;
            default:
                if (i2 != 0) {
                    bxaVar.Q0();
                    bxaVar.k2 = bxaVar.j2;
                    return;
                }
                return;
        }
    }
}
