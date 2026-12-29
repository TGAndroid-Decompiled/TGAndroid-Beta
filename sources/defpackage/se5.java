package defpackage;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.ui.ActionBar.a;
public final class se5 extends sh9 {
    public final byte a;
    public final og5 b;

    public se5(og5 og5Var, byte b) {
        this.a = b;
        this.b = og5Var;
    }

    @Override
    public final void a(RecyclerView recyclerView, int i) {
        mg9 mg9Var;
        switch (this.a) {
            case 2:
                og5 og5Var = this.b;
                qx qxVar = og5Var.I1;
                if (i == 0) {
                    int M = nm.M(74.0f);
                    qxVar.getChildAt(0);
                    if ((og5Var.r2 - M) + og5Var.u0 < a.getCurrentActionBarHeight() && qxVar.canScrollVertically(1) && (mg9Var = (mg9) qxVar.N(0)) != null) {
                        View view = mg9Var.a;
                        if (view.getTop() > 0) {
                            qxVar.C0(0, view.getTop(), null);
                            return;
                        }
                        return;
                    }
                    return;
                }
                bn5 bn5Var = og5Var.e2;
                if (bn5Var != null) {
                    bn5Var.a();
                }
                bn5 bn5Var2 = og5Var.f2;
                if (bn5Var2 != null) {
                    bn5Var2.a();
                    return;
                }
                return;
            default:
                return;
        }
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        oe2 oe2Var;
        byte b = this.a;
        og5 og5Var = this.b;
        switch (b) {
            case 0:
                og5Var.b.invalidate();
                return;
            case 1:
                og5Var.b.invalidate();
                og5Var.S3.invalidate();
                return;
            default:
                if (og5Var.I1.getChildCount() > 0 && (oe2Var = og5Var.S2) != null) {
                    if (!oe2Var.u && !oe2Var.t && og5Var.Q1.M0() > og5Var.H1.J - 5) {
                        og5Var.S2.l(false);
                    }
                    og5Var.B1();
                    og5Var.b.invalidate();
                    return;
                }
                return;
        }
    }
}
