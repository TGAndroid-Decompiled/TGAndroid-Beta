package defpackage;

import android.content.Context;
import android.text.TextUtils;
import org.telegram.ui.ActionBar.e;
public final class iqa extends l5a {
    public final qsa J;

    public iqa(qsa qsaVar, Context context, e eVar, int i, long j, yxb yxbVar) {
        super(context, eVar, i, j, yxbVar);
        this.J = qsaVar;
    }

    @Override
    public final void b(boolean z) {
        lqa lqaVar = this.J.L0;
        lqaVar.setAlpha(1.0f - this.F);
        lqaVar.setPivotX(lqaVar.getWidth() / 2.0f);
        lqaVar.setScaleX(((1.0f - this.F) * 0.2f) + 0.8f);
        lqaVar.setPivotY(bm.M(48.0f));
        lqaVar.setScaleY(((1.0f - this.F) * 0.2f) + 0.8f);
    }

    @Override
    public final boolean f(xd9 xd9Var) {
        boolean z;
        wqa wqaVar;
        boolean z2;
        qsa qsaVar = this.J;
        t7 t7Var = qsaVar.q0;
        if (t7Var == null) {
            return false;
        }
        qsaVar.Z0 = xd9Var;
        String obj = t7Var.getSearchField().getText().toString();
        if (obj.length() == 0 && qsaVar.Z0 == null) {
            z = false;
        } else {
            z = true;
        }
        qsaVar.X0 = z;
        qsaVar.E1(false);
        int i = qsaVar.n0[0].F;
        if (i == 11) {
            csa csaVar = qsaVar.V;
            if (csaVar != null) {
                csaVar.E(qsaVar.Z0, obj);
            }
            bm.w1(t7Var.getSearchField());
            return true;
        }
        if (i == 12 && (wqaVar = qsaVar.W) != null) {
            ow1 ow1Var = wqaVar.a;
            ht1 ht1Var = ow1Var.D1;
            if (ht1Var != null) {
                ht1Var.e(xd9Var, true);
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
        qsa qsaVar = this.J;
        iqa iqaVar = qsaVar.M0;
        if (qsaVar.Y0 && ((qsaVar.getSelectedTab() == 11 || qsaVar.getSelectedTab() == 12) && iqaVar.a())) {
            z2 = true;
        } else {
            z2 = false;
        }
        g(z2);
        t7 t7Var = qsaVar.p0;
        if (t7Var != null) {
            if (a() && qsaVar.y1.getUserConfig().p()) {
                i2 = 2131232453;
            } else {
                i2 = 2131232512;
            }
            gb9 gb9Var = t7Var.y;
            if (gb9Var != null && t7Var.E != i2) {
                if (z) {
                    t7Var.E = i2;
                    bm.O3(gb9Var, i2);
                } else {
                    t7Var.E = i2;
                    gb9Var.setImageResource(i2);
                }
            }
        }
        t7 t7Var2 = qsaVar.q0;
        if (t7Var2 != null) {
            if (iqaVar != null && iqaVar.a() && qsaVar.getSelectedTab() == 11) {
                i = 2131745508;
            } else {
                i = 2131745476;
            }
            t7Var2.setSearchFieldHint(hi6.M0(i, null));
        }
    }
}
