package defpackage;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.ui.ActionBar.a;
public final class qe5 extends ag9 {
    public final byte a;
    public final mg5 b;

    public qe5(mg5 mg5Var, byte b) {
        this.a = b;
        this.b = mg5Var;
    }

    @Override
    public final void a(RecyclerView recyclerView, int i) {
        ue9 ue9Var;
        switch (this.a) {
            case 2:
                mg5 mg5Var = this.b;
                qx qxVar = mg5Var.I1;
                if (i == 0) {
                    int M = nm.M(74.0f);
                    qxVar.getChildAt(0);
                    if ((mg5Var.r2 - M) + mg5Var.u0 < a.getCurrentActionBarHeight() && qxVar.canScrollVertically(1) && (ue9Var = (ue9) qxVar.N(0)) != null) {
                        View view = ue9Var.a;
                        if (view.getTop() > 0) {
                            qxVar.C0(0, view.getTop(), null);
                            return;
                        }
                        return;
                    }
                    return;
                }
                zm5 zm5Var = mg5Var.e2;
                if (zm5Var != null) {
                    zm5Var.a();
                }
                zm5 zm5Var2 = mg5Var.f2;
                if (zm5Var2 != null) {
                    zm5Var2.a();
                    return;
                }
                return;
            default:
                return;
        }
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        ne2 ne2Var;
        byte b = this.a;
        mg5 mg5Var = this.b;
        switch (b) {
            case 0:
                mg5Var.b.invalidate();
                return;
            case 1:
                mg5Var.b.invalidate();
                mg5Var.S3.invalidate();
                return;
            default:
                if (mg5Var.I1.getChildCount() > 0 && (ne2Var = mg5Var.S2) != null) {
                    if (!ne2Var.u && !ne2Var.t && mg5Var.Q1.M0() > mg5Var.H1.J - 5) {
                        mg5Var.S2.l(false);
                    }
                    mg5Var.B1();
                    mg5Var.b.invalidate();
                    return;
                }
                return;
        }
    }
}
