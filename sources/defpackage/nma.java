package defpackage;

import android.content.Context;
import android.text.TextUtils;
import org.telegram.ui.ActionBar.e;
public final class nma extends a2a {
    public final uoa J;

    public nma(uoa uoaVar, Context context, e eVar, int i, long j, stb stbVar) {
        super(context, eVar, i, j, stbVar);
        this.J = uoaVar;
    }

    @Override
    public final void b(boolean z) {
        qma qmaVar = this.J.L0;
        qmaVar.setAlpha(1.0f - this.F);
        qmaVar.setPivotX(qmaVar.getWidth() / 2.0f);
        qmaVar.setScaleX(((1.0f - this.F) * 0.2f) + 0.8f);
        qmaVar.setPivotY(ol.M(48.0f));
        qmaVar.setScaleY(((1.0f - this.F) * 0.2f) + 0.8f);
    }

    @Override
    public final boolean f(fa9 fa9Var) {
        boolean z;
        bna bnaVar;
        boolean z2;
        uoa uoaVar = this.J;
        r7 r7Var = uoaVar.q0;
        if (r7Var == null) {
            return false;
        }
        uoaVar.Z0 = fa9Var;
        String obj = r7Var.getSearchField().getText().toString();
        if (obj.length() == 0 && uoaVar.Z0 == null) {
            z = false;
        } else {
            z = true;
        }
        uoaVar.X0 = z;
        uoaVar.z1(false);
        int i = uoaVar.n0[0].F;
        if (i == 11) {
            goa goaVar = uoaVar.V;
            if (goaVar != null) {
                goaVar.E(uoaVar.Z0, obj);
            }
            ol.u1(r7Var.getSearchField());
            return true;
        }
        if (i == 12 && (bnaVar = uoaVar.W) != null) {
            iw1 iw1Var = bnaVar.a;
            zs1 zs1Var = iw1Var.D1;
            if (zs1Var != null) {
                zs1Var.e(fa9Var, true);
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
        uoa uoaVar = this.J;
        nma nmaVar = uoaVar.M0;
        if (uoaVar.Y0 && ((uoaVar.getSelectedTab() == 11 || uoaVar.getSelectedTab() == 12) && nmaVar.a())) {
            z2 = true;
        } else {
            z2 = false;
        }
        g(z2);
        r7 r7Var = uoaVar.p0;
        if (r7Var != null) {
            if (a() && uoaVar.y1.getUserConfig().p()) {
                i2 = 2131232451;
            } else {
                i2 = 2131232506;
            }
            o79 o79Var = r7Var.y;
            if (o79Var != null && r7Var.E != i2) {
                if (z) {
                    r7Var.E = i2;
                    ol.M3(o79Var, i2);
                } else {
                    r7Var.E = i2;
                    o79Var.setImageResource(i2);
                }
            }
        }
        r7 r7Var2 = uoaVar.q0;
        if (r7Var2 != null) {
            if (nmaVar != null && nmaVar.a() && uoaVar.getSelectedTab() == 11) {
                i = 2131745583;
            } else {
                i = 2131745551;
            }
            r7Var2.setSearchFieldHint(pf6.M0(i, null));
        }
    }
}
