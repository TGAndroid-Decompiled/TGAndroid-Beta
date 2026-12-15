package defpackage;

import android.content.Context;
import android.text.TextUtils;
import org.telegram.ui.ActionBar.e;
public final class lqa extends o5a {
    public final tsa J;

    public lqa(tsa tsaVar, Context context, e eVar, int i, long j, cyb cybVar) {
        super(context, eVar, i, j, cybVar);
        this.J = tsaVar;
    }

    @Override
    public final void b(boolean z) {
        oqa oqaVar = this.J.L0;
        oqaVar.setAlpha(1.0f - this.F);
        oqaVar.setPivotX(oqaVar.getWidth() / 2.0f);
        oqaVar.setScaleX(((1.0f - this.F) * 0.2f) + 0.8f);
        oqaVar.setPivotY(bm.M(48.0f));
        oqaVar.setScaleY(((1.0f - this.F) * 0.2f) + 0.8f);
    }

    @Override
    public final boolean f(ae9 ae9Var) {
        boolean z;
        zqa zqaVar;
        boolean z2;
        tsa tsaVar = this.J;
        t7 t7Var = tsaVar.q0;
        if (t7Var == null) {
            return false;
        }
        tsaVar.Z0 = ae9Var;
        String obj = t7Var.getSearchField().getText().toString();
        if (obj.length() == 0 && tsaVar.Z0 == null) {
            z = false;
        } else {
            z = true;
        }
        tsaVar.X0 = z;
        tsaVar.E1(false);
        int i = tsaVar.n0[0].F;
        if (i == 11) {
            fsa fsaVar = tsaVar.V;
            if (fsaVar != null) {
                fsaVar.E(tsaVar.Z0, obj);
            }
            bm.w1(t7Var.getSearchField());
            return true;
        }
        if (i == 12 && (zqaVar = tsaVar.W) != null) {
            ow1 ow1Var = zqaVar.a;
            ht1 ht1Var = ow1Var.D1;
            if (ht1Var != null) {
                ht1Var.e(ae9Var, true);
            }
            if (TextUtils.isEmpty(ow1Var.I3) && ow1Var.F3 == null) {
                z2 = false;
            } else {
                z2 = true;
            }
            ow1Var.H3 = z2;
            ow1Var.r0 = z2;
            ow1Var.Oc(false);
            ow1Var.rd();
        }
        return true;
    }

    @Override
    public final void h(boolean z) {
        boolean z2;
        int i;
        int i2;
        super.h(z);
        tsa tsaVar = this.J;
        lqa lqaVar = tsaVar.M0;
        if (tsaVar.Y0 && ((tsaVar.getSelectedTab() == 11 || tsaVar.getSelectedTab() == 12) && lqaVar.a())) {
            z2 = true;
        } else {
            z2 = false;
        }
        g(z2);
        t7 t7Var = tsaVar.p0;
        if (t7Var != null) {
            if (a() && tsaVar.y1.getUserConfig().p()) {
                i2 = 2131232453;
            } else {
                i2 = 2131232512;
            }
            jb9 jb9Var = t7Var.y;
            if (jb9Var != null && t7Var.E != i2) {
                if (z) {
                    t7Var.E = i2;
                    bm.O3(jb9Var, i2);
                } else {
                    t7Var.E = i2;
                    jb9Var.setImageResource(i2);
                }
            }
        }
        t7 t7Var2 = tsaVar.q0;
        if (t7Var2 != null) {
            if (lqaVar != null && lqaVar.a() && tsaVar.getSelectedTab() == 11) {
                i = 2131745508;
            } else {
                i = 2131745476;
            }
            t7Var2.setSearchFieldHint(ki6.M0(i, null));
        }
    }
}
