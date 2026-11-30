package defpackage;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public final class gha extends kb9 {
    public final byte a;
    public final dia b;

    public gha(dia diaVar, byte b) {
        this.a = b;
        this.b = diaVar;
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        a21 a21Var;
        byte b = this.a;
        dia diaVar = this.b;
        switch (b) {
            case 0:
                if (i2 != 0) {
                    diaVar.V0();
                    diaVar.l2 = diaVar.k2;
                }
                w21 w21Var = w21.x;
                if (w21Var != null && (a21Var = w21Var.e) != null && (a21Var.getParent() instanceof View) && ((View) w21.x.e.getParent()).getParent() == diaVar.w1) {
                    w21.e();
                    return;
                }
                return;
            case 1:
                if (i2 != 0) {
                    diaVar.V0();
                    diaVar.l2 = diaVar.k2;
                    return;
                }
                return;
            default:
                if (i2 != 0) {
                    diaVar.V0();
                    diaVar.l2 = diaVar.k2;
                    return;
                }
                return;
        }
    }
}
