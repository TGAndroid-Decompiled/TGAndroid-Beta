package defpackage;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public final class mva extends lo9 {
    public final byte a;
    public final jwa b;

    public mva(jwa jwaVar, byte b) {
        this.a = b;
        this.b = jwaVar;
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        y41 y41Var;
        byte b = this.a;
        jwa jwaVar = this.b;
        switch (b) {
            case 0:
                if (i2 != 0) {
                    jwaVar.Q0();
                    jwaVar.k2 = jwaVar.j2;
                }
                u51 u51Var = u51.x;
                if (u51Var != null && (y41Var = u51Var.e) != null && (y41Var.getParent() instanceof View) && ((View) u51.x.e.getParent()).getParent() == jwaVar.v1) {
                    u51.e();
                    return;
                }
                return;
            case 1:
                if (i2 != 0) {
                    jwaVar.Q0();
                    jwaVar.k2 = jwaVar.j2;
                    return;
                }
                return;
            default:
                if (i2 != 0) {
                    jwaVar.Q0();
                    jwaVar.k2 = jwaVar.j2;
                    return;
                }
                return;
        }
    }
}
