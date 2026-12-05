package defpackage;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public final class ika extends ke9 {
    public final byte a;
    public final fla b;

    public ika(fla flaVar, byte b) {
        this.a = b;
        this.b = flaVar;
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        y21 y21Var;
        byte b = this.a;
        fla flaVar = this.b;
        switch (b) {
            case 0:
                if (i2 != 0) {
                    flaVar.P0();
                    flaVar.h2 = flaVar.g2;
                }
                u31 u31Var = u31.x;
                if (u31Var != null && (y21Var = u31Var.e) != null && (y21Var.getParent() instanceof View) && ((View) u31.x.e.getParent()).getParent() == flaVar.s1) {
                    u31.e();
                    return;
                }
                return;
            case 1:
                if (i2 != 0) {
                    flaVar.P0();
                    flaVar.h2 = flaVar.g2;
                    return;
                }
                return;
            default:
                if (i2 != 0) {
                    flaVar.P0();
                    flaVar.h2 = flaVar.g2;
                    return;
                }
                return;
        }
    }
}
