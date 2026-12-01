package defpackage;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public final class kia extends oc9 {
    public final byte a;
    public final ija b;

    public kia(ija ijaVar, byte b) {
        this.a = b;
        this.b = ijaVar;
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        l21 l21Var;
        byte b = this.a;
        ija ijaVar = this.b;
        switch (b) {
            case 0:
                if (i2 != 0) {
                    ijaVar.P0();
                    ijaVar.h2 = ijaVar.g2;
                }
                h31 h31Var = h31.x;
                if (h31Var != null && (l21Var = h31Var.e) != null && (l21Var.getParent() instanceof View) && ((View) h31.x.e.getParent()).getParent() == ijaVar.s1) {
                    h31.e();
                    return;
                }
                return;
            case 1:
                if (i2 != 0) {
                    ijaVar.P0();
                    ijaVar.h2 = ijaVar.g2;
                    return;
                }
                return;
            default:
                if (i2 != 0) {
                    ijaVar.P0();
                    ijaVar.h2 = ijaVar.g2;
                    return;
                }
                return;
        }
    }
}
