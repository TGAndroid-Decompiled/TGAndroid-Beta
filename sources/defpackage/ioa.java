package defpackage;

import android.content.Context;
import android.text.TextUtils;
import org.telegram.ui.ActionBar.e;
public final class ioa extends r3a {
    public final oqa J;

    public ioa(oqa oqaVar, Context context, e eVar, int i, long j, nvb nvbVar) {
        super(context, eVar, i, j, nvbVar);
        this.J = oqaVar;
    }

    @Override
    public final void b(boolean z) {
        loa loaVar = this.J.L0;
        loaVar.setAlpha(1.0f - this.F);
        loaVar.setPivotX(loaVar.getWidth() / 2.0f);
        loaVar.setScaleX(((1.0f - this.F) * 0.2f) + 0.8f);
        loaVar.setPivotY(ul.M(48.0f));
        loaVar.setScaleY(((1.0f - this.F) * 0.2f) + 0.8f);
    }

    @Override
    public final boolean f(wb9 wb9Var) {
        boolean z;
        woa woaVar;
        boolean z2;
        oqa oqaVar = this.J;
        t7 t7Var = oqaVar.q0;
        if (t7Var == null) {
            return false;
        }
        oqaVar.Z0 = wb9Var;
        String obj = t7Var.getSearchField().getText().toString();
        if (obj.length() == 0 && oqaVar.Z0 == null) {
            z = false;
        } else {
            z = true;
        }
        oqaVar.X0 = z;
        oqaVar.E1(false);
        int i = oqaVar.n0[0].F;
        if (i == 11) {
            aqa aqaVar = oqaVar.V;
            if (aqaVar != null) {
                aqaVar.E(oqaVar.Z0, obj);
            }
            ul.v1(t7Var.getSearchField());
            return true;
        }
        if (i == 12 && (woaVar = oqaVar.W) != null) {
            nw1 nw1Var = woaVar.a;
            ft1 ft1Var = nw1Var.D1;
            if (ft1Var != null) {
                ft1Var.e(wb9Var, true);
            }
            if (TextUtils.isEmpty(nw1Var.I3) && nw1Var.F3 == null) {
                z2 = false;
            } else {
                z2 = true;
            }
            nw1Var.H3 = z2;
            nw1Var.r0 = z2;
            nw1Var.Qc(false);
            nw1Var.sd();
        }
        return true;
    }

    @Override
    public final void h(boolean z) {
        boolean z2;
        int i;
        int i2;
        super.h(z);
        oqa oqaVar = this.J;
        ioa ioaVar = oqaVar.M0;
        if (oqaVar.Y0 && ((oqaVar.getSelectedTab() == 11 || oqaVar.getSelectedTab() == 12) && ioaVar.a())) {
            z2 = true;
        } else {
            z2 = false;
        }
        g(z2);
        t7 t7Var = oqaVar.p0;
        if (t7Var != null) {
            if (a() && oqaVar.y1.getUserConfig().p()) {
                i2 = 2131232451;
            } else {
                i2 = 2131232510;
            }
            g99 g99Var = t7Var.y;
            if (g99Var != null && t7Var.E != i2) {
                if (z) {
                    t7Var.E = i2;
                    ul.N3(g99Var, i2);
                } else {
                    t7Var.E = i2;
                    g99Var.setImageResource(i2);
                }
            }
        }
        t7 t7Var2 = oqaVar.q0;
        if (t7Var2 != null) {
            if (ioaVar != null && ioaVar.a() && oqaVar.getSelectedTab() == 11) {
                i = 2131745541;
            } else {
                i = 2131745509;
            }
            t7Var2.setSearchFieldHint(fg6.M0(i, null));
        }
    }
}
