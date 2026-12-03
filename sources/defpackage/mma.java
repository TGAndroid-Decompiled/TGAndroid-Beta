package defpackage;

import android.content.Context;
import android.text.TextUtils;
import org.telegram.ui.ActionBar.e;
public final class mma extends z1a {
    public final toa J;

    public mma(toa toaVar, Context context, e eVar, int i, long j, rtb rtbVar) {
        super(context, eVar, i, j, rtbVar);
        this.J = toaVar;
    }

    @Override
    public final void b(boolean z) {
        pma pmaVar = this.J.L0;
        pmaVar.setAlpha(1.0f - this.F);
        pmaVar.setPivotX(pmaVar.getWidth() / 2.0f);
        pmaVar.setScaleX(((1.0f - this.F) * 0.2f) + 0.8f);
        pmaVar.setPivotY(ol.M(48.0f));
        pmaVar.setScaleY(((1.0f - this.F) * 0.2f) + 0.8f);
    }

    @Override
    public final boolean f(ea9 ea9Var) {
        boolean z;
        ana anaVar;
        boolean z2;
        toa toaVar = this.J;
        r7 r7Var = toaVar.q0;
        if (r7Var == null) {
            return false;
        }
        toaVar.Z0 = ea9Var;
        String obj = r7Var.getSearchField().getText().toString();
        if (obj.length() == 0 && toaVar.Z0 == null) {
            z = false;
        } else {
            z = true;
        }
        toaVar.X0 = z;
        toaVar.z1(false);
        int i = toaVar.n0[0].F;
        if (i == 11) {
            foa foaVar = toaVar.V;
            if (foaVar != null) {
                foaVar.E(toaVar.Z0, obj);
            }
            ol.u1(r7Var.getSearchField());
            return true;
        }
        if (i == 12 && (anaVar = toaVar.W) != null) {
            iw1 iw1Var = anaVar.a;
            zs1 zs1Var = iw1Var.D1;
            if (zs1Var != null) {
                zs1Var.e(ea9Var, true);
            }
            if (TextUtils.isEmpty(iw1Var.I3) && iw1Var.F3 == null) {
                z2 = false;
            } else {
                z2 = true;
            }
            iw1Var.H3 = z2;
            iw1Var.r0 = z2;
            iw1Var.Pc(false);
            iw1Var.qd();
        }
        return true;
    }

    @Override
    public final void h(boolean z) {
        boolean z2;
        int i;
        int i2;
        super.h(z);
        toa toaVar = this.J;
        mma mmaVar = toaVar.M0;
        if (toaVar.Y0 && ((toaVar.getSelectedTab() == 11 || toaVar.getSelectedTab() == 12) && mmaVar.a())) {
            z2 = true;
        } else {
            z2 = false;
        }
        g(z2);
        r7 r7Var = toaVar.p0;
        if (r7Var != null) {
            if (a() && toaVar.y1.getUserConfig().p()) {
                i2 = 2131232451;
            } else {
                i2 = 2131232506;
            }
            n79 n79Var = r7Var.y;
            if (n79Var != null && r7Var.E != i2) {
                if (z) {
                    r7Var.E = i2;
                    ol.M3(n79Var, i2);
                } else {
                    r7Var.E = i2;
                    n79Var.setImageResource(i2);
                }
            }
        }
        r7 r7Var2 = toaVar.q0;
        if (r7Var2 != null) {
            if (mmaVar != null && mmaVar.a() && toaVar.getSelectedTab() == 11) {
                i = 2131745583;
            } else {
                i = 2131745551;
            }
            r7Var2.setSearchFieldHint(of6.M0(i, null));
        }
    }
}
