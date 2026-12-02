package defpackage;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public final class bja extends fd9 {
    public final byte a;
    public final zja b;

    public bja(zja zjaVar, byte b) {
        this.a = b;
        this.b = zjaVar;
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        x21 x21Var;
        byte b = this.a;
        zja zjaVar = this.b;
        switch (b) {
            case 0:
                if (i2 != 0) {
                    zjaVar.P0();
                    zjaVar.h2 = zjaVar.g2;
                }
                t31 t31Var = t31.x;
                if (t31Var != null && (x21Var = t31Var.e) != null && (x21Var.getParent() instanceof View) && ((View) t31.x.e.getParent()).getParent() == zjaVar.s1) {
                    t31.e();
                    return;
                }
                return;
            case 1:
                if (i2 != 0) {
                    zjaVar.P0();
                    zjaVar.h2 = zjaVar.g2;
                    return;
                }
                return;
            default:
                if (i2 != 0) {
                    zjaVar.P0();
                    zjaVar.h2 = zjaVar.g2;
                    return;
                }
                return;
        }
    }
}
