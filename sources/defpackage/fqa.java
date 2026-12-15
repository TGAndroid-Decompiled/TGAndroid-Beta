package defpackage;

import android.content.Context;
import android.text.TextUtils;
import org.telegram.ui.ActionBar.e;
public final class fqa extends i5a {
    public final nsa J;

    public fqa(nsa nsaVar, Context context, e eVar, int i, long j, rxb rxbVar) {
        super(context, eVar, i, j, rxbVar);
        this.J = nsaVar;
    }

    @Override
    public final void b(boolean z) {
        iqa iqaVar = this.J.L0;
        iqaVar.setAlpha(1.0f - this.F);
        iqaVar.setPivotX(iqaVar.getWidth() / 2.0f);
        iqaVar.setScaleX(((1.0f - this.F) * 0.2f) + 0.8f);
        iqaVar.setPivotY(bm.M(48.0f));
        iqaVar.setScaleY(((1.0f - this.F) * 0.2f) + 0.8f);
    }

    @Override
    public final boolean f(ud9 ud9Var) {
        boolean z;
        tqa tqaVar;
        boolean z2;
        nsa nsaVar = this.J;
        t7 t7Var = nsaVar.q0;
        if (t7Var == null) {
            return false;
        }
        nsaVar.Z0 = ud9Var;
        String obj = t7Var.getSearchField().getText().toString();
        if (obj.length() == 0 && nsaVar.Z0 == null) {
            z = false;
        } else {
            z = true;
        }
        nsaVar.X0 = z;
        nsaVar.E1(false);
        int i = nsaVar.n0[0].F;
        if (i == 11) {
            zra zraVar = nsaVar.V;
            if (zraVar != null) {
                zraVar.E(nsaVar.Z0, obj);
            }
            bm.w1(t7Var.getSearchField());
            return true;
        }
        if (i == 12 && (tqaVar = nsaVar.W) != null) {
            ow1 ow1Var = tqaVar.a;
            ht1 ht1Var = ow1Var.D1;
            if (ht1Var != null) {
                ht1Var.e(ud9Var, true);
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
        nsa nsaVar = this.J;
        fqa fqaVar = nsaVar.M0;
        if (nsaVar.Y0 && ((nsaVar.getSelectedTab() == 11 || nsaVar.getSelectedTab() == 12) && fqaVar.a())) {
            z2 = true;
        } else {
            z2 = false;
        }
        g(z2);
        t7 t7Var = nsaVar.p0;
        if (t7Var != null) {
            if (a() && nsaVar.y1.getUserConfig().p()) {
                i2 = 2131232453;
            } else {
                i2 = 2131232512;
            }
            db9 db9Var = t7Var.y;
            if (db9Var != null && t7Var.E != i2) {
                if (z) {
                    t7Var.E = i2;
                    bm.O3(db9Var, i2);
                } else {
                    t7Var.E = i2;
                    db9Var.setImageResource(i2);
                }
            }
        }
        t7 t7Var2 = nsaVar.q0;
        if (t7Var2 != null) {
            if (fqaVar != null && fqaVar.a() && nsaVar.getSelectedTab() == 11) {
                i = 2131745508;
            } else {
                i = 2131745476;
            }
            t7Var2.setSearchFieldHint(fi6.M0(i, null));
        }
    }
}
