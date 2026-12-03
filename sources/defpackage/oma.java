package defpackage;

import android.content.Context;
import android.text.TextUtils;
import org.telegram.ui.ActionBar.e;
public final class oma extends a2a {
    public final uoa J;

    public oma(uoa uoaVar, Context context, e eVar, int i, long j, stb stbVar) {
        super(context, eVar, i, j, stbVar);
        this.J = uoaVar;
    }

    @Override
    public final void b(boolean z) {
        rma rmaVar = this.J.L0;
        rmaVar.setAlpha(1.0f - this.F);
        rmaVar.setPivotX(rmaVar.getWidth() / 2.0f);
        rmaVar.setScaleX(((1.0f - this.F) * 0.2f) + 0.8f);
        rmaVar.setPivotY(pl.M(48.0f));
        rmaVar.setScaleY(((1.0f - this.F) * 0.2f) + 0.8f);
    }

    @Override
    public final boolean f(ga9 ga9Var) {
        boolean z;
        cna cnaVar;
        boolean z2;
        uoa uoaVar = this.J;
        r7 r7Var = uoaVar.q0;
        if (r7Var == null) {
            return false;
        }
        uoaVar.Z0 = ga9Var;
        String obj = r7Var.getSearchField().getText().toString();
        if (obj.length() == 0 && uoaVar.Z0 == null) {
            z = false;
        } else {
            z = true;
        }
        uoaVar.X0 = z;
        uoaVar.E1(false);
        int i = uoaVar.n0[0].F;
        if (i == 11) {
            goa goaVar = uoaVar.V;
            if (goaVar != null) {
                goaVar.E(uoaVar.Z0, obj);
            }
            pl.v1(r7Var.getSearchField());
            return true;
        }
        if (i == 12 && (cnaVar = uoaVar.W) != null) {
            jw1 jw1Var = cnaVar.a;
            at1 at1Var = jw1Var.D1;
            if (at1Var != null) {
                at1Var.e(ga9Var, true);
            }
            if (TextUtils.isEmpty(jw1Var.I3) && jw1Var.F3 == null) {
                z2 = false;
            } else {
                z2 = true;
            }
            jw1Var.H3 = z2;
            jw1Var.r0 = z2;
            jw1Var.Oc(false);
            jw1Var.qd();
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
        oma omaVar = uoaVar.M0;
        if (uoaVar.Y0 && ((uoaVar.getSelectedTab() == 11 || uoaVar.getSelectedTab() == 12) && omaVar.a())) {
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
                    pl.N3(o79Var, i2);
                } else {
                    r7Var.E = i2;
                    o79Var.setImageResource(i2);
                }
            }
        }
        r7 r7Var2 = uoaVar.q0;
        if (r7Var2 != null) {
            if (omaVar != null && omaVar.a() && uoaVar.getSelectedTab() == 11) {
                i = 2131745580;
            } else {
                i = 2131745548;
            }
            r7Var2.setSearchFieldHint(qf6.M0(i, null));
        }
    }
}
