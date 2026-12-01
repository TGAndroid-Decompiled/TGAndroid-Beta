package defpackage;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public final class hia extends lc9 {
    public final byte a;
    public final fja b;

    public hia(fja fjaVar, byte b) {
        this.a = b;
        this.b = fjaVar;
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        l21 l21Var;
        byte b = this.a;
        fja fjaVar = this.b;
        switch (b) {
            case 0:
                if (i2 != 0) {
                    fjaVar.P0();
                    fjaVar.h2 = fjaVar.g2;
                }
                h31 h31Var = h31.x;
                if (h31Var != null && (l21Var = h31Var.e) != null && (l21Var.getParent() instanceof View) && ((View) h31.x.e.getParent()).getParent() == fjaVar.s1) {
                    h31.e();
                    return;
                }
                return;
            case 1:
                if (i2 != 0) {
                    fjaVar.P0();
                    fjaVar.h2 = fjaVar.g2;
                    return;
                }
                return;
            default:
                if (i2 != 0) {
                    fjaVar.P0();
                    fjaVar.h2 = fjaVar.g2;
                    return;
                }
                return;
        }
    }
}
