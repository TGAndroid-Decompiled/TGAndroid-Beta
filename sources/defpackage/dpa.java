package defpackage;

import android.content.Context;
import android.text.TextUtils;
import org.telegram.ui.ActionBar.e;
public final class dpa extends m4a {
    public final kra J;

    public dpa(kra kraVar, Context context, e eVar, int i, long j, iwb iwbVar) {
        super(context, eVar, i, j, iwbVar);
        this.J = kraVar;
    }

    @Override
    public final void b(boolean z) {
        gpa gpaVar = this.J.L0;
        gpaVar.setAlpha(1.0f - this.F);
        gpaVar.setPivotX(gpaVar.getWidth() / 2.0f);
        gpaVar.setScaleX(((1.0f - this.F) * 0.2f) + 0.8f);
        gpaVar.setPivotY(bm.M(48.0f));
        gpaVar.setScaleY(((1.0f - this.F) * 0.2f) + 0.8f);
    }

    @Override
    public final boolean f(bd9 bd9Var) {
        boolean z;
        rpa rpaVar;
        boolean z2;
        kra kraVar = this.J;
        t7 t7Var = kraVar.q0;
        if (t7Var == null) {
            return false;
        }
        kraVar.Z0 = bd9Var;
        String obj = t7Var.getSearchField().getText().toString();
        if (obj.length() == 0 && kraVar.Z0 == null) {
            z = false;
        } else {
            z = true;
        }
        kraVar.X0 = z;
        kraVar.E1(false);
        int i = kraVar.n0[0].F;
        if (i == 11) {
            wqa wqaVar = kraVar.V;
            if (wqaVar != null) {
                wqaVar.E(kraVar.Z0, obj);
            }
            bm.w1(t7Var.getSearchField());
            return true;
        }
        if (i == 12 && (rpaVar = kraVar.W) != null) {
            rw1 rw1Var = rpaVar.a;
            kt1 kt1Var = rw1Var.D1;
            if (kt1Var != null) {
                kt1Var.e(bd9Var, true);
            }
            if (TextUtils.isEmpty(rw1Var.I3) && rw1Var.F3 == null) {
                z2 = false;
            } else {
                z2 = true;
            }
            rw1Var.H3 = z2;
            rw1Var.r0 = z2;
            rw1Var.Qc(false);
            rw1Var.sd();
        }
        return true;
    }

    @Override
    public final void h(boolean z) {
        boolean z2;
        int i;
        int i2;
        super.h(z);
        kra kraVar = this.J;
        dpa dpaVar = kraVar.M0;
        if (kraVar.Y0 && ((kraVar.getSelectedTab() == 11 || kraVar.getSelectedTab() == 12) && dpaVar.a())) {
            z2 = true;
        } else {
            z2 = false;
        }
        g(z2);
        t7 t7Var = kraVar.p0;
        if (t7Var != null) {
            if (a() && kraVar.y1.getUserConfig().p()) {
                i2 = 2131232453;
            } else {
                i2 = 2131232512;
            }
            la9 la9Var = t7Var.y;
            if (la9Var != null && t7Var.E != i2) {
                if (z) {
                    t7Var.E = i2;
                    bm.O3(la9Var, i2);
                } else {
                    t7Var.E = i2;
                    la9Var.setImageResource(i2);
                }
            }
        }
        t7 t7Var2 = kraVar.q0;
        if (t7Var2 != null) {
            if (dpaVar != null && dpaVar.a() && kraVar.getSelectedTab() == 11) {
                i = 2131745532;
            } else {
                i = 2131745500;
            }
            t7Var2.setSearchFieldHint(kh6.M0(i, null));
        }
    }
}
