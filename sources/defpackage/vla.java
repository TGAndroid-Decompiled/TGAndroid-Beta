package defpackage;

import android.content.Context;
import android.text.TextUtils;
import org.telegram.ui.ActionBar.e;
public final class vla extends g1a {
    public final coa J;

    public vla(coa coaVar, Context context, e eVar, int i, long j, vsb vsbVar) {
        super(context, eVar, i, j, vsbVar);
        this.J = coaVar;
    }

    @Override
    public final void b(boolean z) {
        yla ylaVar = this.J.L0;
        ylaVar.setAlpha(1.0f - this.F);
        ylaVar.setPivotX(ylaVar.getWidth() / 2.0f);
        ylaVar.setScaleX(((1.0f - this.F) * 0.2f) + 0.8f);
        ylaVar.setPivotY(gl.M(48.0f));
        ylaVar.setScaleY(((1.0f - this.F) * 0.2f) + 0.8f);
    }

    @Override
    public final boolean f(k99 k99Var) {
        boolean z;
        jma jmaVar;
        boolean z2;
        coa coaVar = this.J;
        r7 r7Var = coaVar.q0;
        if (r7Var == null) {
            return false;
        }
        coaVar.Z0 = k99Var;
        String obj = r7Var.getSearchField().getText().toString();
        if (obj.length() == 0 && coaVar.Z0 == null) {
            z = false;
        } else {
            z = true;
        }
        coaVar.X0 = z;
        coaVar.z1(false);
        int i = coaVar.n0[0].F;
        if (i == 11) {
            ona onaVar = coaVar.V;
            if (onaVar != null) {
                onaVar.E(coaVar.Z0, obj);
            }
            gl.u1(r7Var.getSearchField());
            return true;
        }
        if (i == 12 && (jmaVar = coaVar.W) != null) {
            vv1 vv1Var = jmaVar.a;
            ms1 ms1Var = vv1Var.D1;
            if (ms1Var != null) {
                ms1Var.e(k99Var, true);
            }
            if (TextUtils.isEmpty(vv1Var.I3) && vv1Var.F3 == null) {
                z2 = false;
            } else {
                z2 = true;
            }
            vv1Var.H3 = z2;
            vv1Var.r0 = z2;
            vv1Var.Nc(false);
            vv1Var.od();
        }
        return true;
    }

    @Override
    public final void h(boolean z) {
        boolean z2;
        int i;
        int i2;
        super.h(z);
        coa coaVar = this.J;
        vla vlaVar = coaVar.M0;
        if (coaVar.Y0 && ((coaVar.getSelectedTab() == 11 || coaVar.getSelectedTab() == 12) && vlaVar.a())) {
            z2 = true;
        } else {
            z2 = false;
        }
        g(z2);
        r7 r7Var = coaVar.p0;
        if (r7Var != null) {
            if (a() && coaVar.y1.getUserConfig().p()) {
                i2 = 2131232451;
            } else {
                i2 = 2131232505;
            }
            r69 r69Var = r7Var.y;
            if (r69Var != null && r7Var.E != i2) {
                if (z) {
                    r7Var.E = i2;
                    gl.M3(r69Var, i2);
                } else {
                    r7Var.E = i2;
                    r69Var.setImageResource(i2);
                }
            }
        }
        r7 r7Var2 = coaVar.q0;
        if (r7Var2 != null) {
            if (vlaVar != null && vlaVar.a() && coaVar.getSelectedTab() == 11) {
                i = 2131745588;
            } else {
                i = 2131745556;
            }
            r7Var2.setSearchFieldHint(ue6.M0(i, null));
        }
    }
}
