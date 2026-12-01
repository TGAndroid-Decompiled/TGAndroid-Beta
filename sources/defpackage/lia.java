package defpackage;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public final class lia extends pc9 {
    public final byte a;
    public final jja b;

    public lia(jja jjaVar, byte b) {
        this.a = b;
        this.b = jjaVar;
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        l21 l21Var;
        byte b = this.a;
        jja jjaVar = this.b;
        switch (b) {
            case 0:
                if (i2 != 0) {
                    jjaVar.P0();
                    jjaVar.h2 = jjaVar.g2;
                }
                h31 h31Var = h31.x;
                if (h31Var != null && (l21Var = h31Var.e) != null && (l21Var.getParent() instanceof View) && ((View) h31.x.e.getParent()).getParent() == jjaVar.s1) {
                    h31.e();
                    return;
                }
                return;
            case 1:
                if (i2 != 0) {
                    jjaVar.P0();
                    jjaVar.h2 = jjaVar.g2;
                    return;
                }
                return;
            default:
                if (i2 != 0) {
                    jjaVar.P0();
                    jjaVar.h2 = jjaVar.g2;
                    return;
                }
                return;
        }
    }
}
