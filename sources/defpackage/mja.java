package defpackage;

import android.content.Context;
import android.text.TextUtils;
import org.telegram.ui.ActionBar.e;
public final class mja extends zy9 {
    public final sla J;

    public mja(sla slaVar, Context context, e eVar, int i, long j, kqb kqbVar) {
        super(context, eVar, i, j, kqbVar);
        this.J = slaVar;
    }

    @Override
    public final void b(boolean z) {
        pja pjaVar = this.J.L0;
        pjaVar.setAlpha(1.0f - this.F);
        pjaVar.setPivotX(pjaVar.getWidth() / 2.0f);
        pjaVar.setScaleX(((1.0f - this.F) * 0.2f) + 0.8f);
        pjaVar.setPivotY(gl.M(48.0f));
        pjaVar.setScaleY(((1.0f - this.F) * 0.2f) + 0.8f);
    }

    @Override
    public final boolean f(e79 e79Var) {
        boolean z;
        aka akaVar;
        boolean z2;
        sla slaVar = this.J;
        r7 r7Var = slaVar.q0;
        if (r7Var == null) {
            return false;
        }
        slaVar.Z0 = e79Var;
        String obj = r7Var.getSearchField().getText().toString();
        if (obj.length() == 0 && slaVar.Z0 == null) {
            z = false;
        } else {
            z = true;
        }
        slaVar.X0 = z;
        slaVar.z1(false);
        int i = slaVar.n0[0].F;
        if (i == 11) {
            ela elaVar = slaVar.V;
            if (elaVar != null) {
                elaVar.E(slaVar.Z0, obj);
            }
            gl.u1(r7Var.getSearchField());
            return true;
        }
        if (i == 12 && (akaVar = slaVar.W) != null) {
            jv1 jv1Var = akaVar.a;
            bs1 bs1Var = jv1Var.D1;
            if (bs1Var != null) {
                bs1Var.e(e79Var, true);
            }
            if (TextUtils.isEmpty(jv1Var.I3) && jv1Var.F3 == null) {
                z2 = false;
            } else {
                z2 = true;
            }
            jv1Var.H3 = z2;
            jv1Var.r0 = z2;
            jv1Var.Oc(false);
            jv1Var.pd();
        }
        return true;
    }

    @Override
    public final void h(boolean z) {
        boolean z2;
        int i;
        int i2;
        super.h(z);
        sla slaVar = this.J;
        mja mjaVar = slaVar.M0;
        if (slaVar.Y0 && ((slaVar.getSelectedTab() == 11 || slaVar.getSelectedTab() == 12) && mjaVar.a())) {
            z2 = true;
        } else {
            z2 = false;
        }
        g(z2);
        r7 r7Var = slaVar.p0;
        if (r7Var != null) {
            if (a() && slaVar.y1.getUserConfig().p()) {
                i2 = 2131232451;
            } else {
                i2 = 2131232505;
            }
            m49 m49Var = r7Var.y;
            if (m49Var != null && r7Var.E != i2) {
                if (z) {
                    r7Var.E = i2;
                    gl.M3(m49Var, i2);
                } else {
                    r7Var.E = i2;
                    m49Var.setImageResource(i2);
                }
            }
        }
        r7 r7Var2 = slaVar.q0;
        if (r7Var2 != null) {
            if (mjaVar != null && mjaVar.a() && slaVar.getSelectedTab() == 11) {
                i = 2131745588;
            } else {
                i = 2131745556;
            }
            r7Var2.setSearchFieldHint(sc6.M0(i, null));
        }
    }
}
