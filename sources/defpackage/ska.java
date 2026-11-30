package defpackage;

import android.content.Context;
import android.text.TextUtils;
import org.telegram.ui.ActionBar.e;
public final class ska extends g0a {
    public final yma J;

    public ska(yma ymaVar, Context context, e eVar, int i, long j, trb trbVar) {
        super(context, eVar, i, j, trbVar);
        this.J = ymaVar;
    }

    @Override
    public final void b(boolean z) {
        vka vkaVar = this.J.L0;
        vkaVar.setAlpha(1.0f - this.F);
        vkaVar.setPivotX(vkaVar.getWidth() / 2.0f);
        vkaVar.setScaleX(((1.0f - this.F) * 0.2f) + 0.8f);
        vkaVar.setPivotY(hl.M(48.0f));
        vkaVar.setScaleY(((1.0f - this.F) * 0.2f) + 0.8f);
    }

    @Override
    public final boolean f(k89 k89Var) {
        boolean z;
        gla glaVar;
        boolean z2;
        yma ymaVar = this.J;
        r7 r7Var = ymaVar.q0;
        if (r7Var == null) {
            return false;
        }
        ymaVar.Z0 = k89Var;
        String obj = r7Var.getSearchField().getText().toString();
        if (obj.length() == 0 && ymaVar.Z0 == null) {
            z = false;
        } else {
            z = true;
        }
        ymaVar.X0 = z;
        ymaVar.z1(false);
        int i = ymaVar.n0[0].F;
        if (i == 11) {
            kma kmaVar = ymaVar.V;
            if (kmaVar != null) {
                kmaVar.E(ymaVar.Z0, obj);
            }
            hl.u1(r7Var.getSearchField());
            return true;
        }
        if (i == 12 && (glaVar = ymaVar.W) != null) {
            jv1 jv1Var = glaVar.a;
            bs1 bs1Var = jv1Var.D1;
            if (bs1Var != null) {
                bs1Var.e(k89Var, true);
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
        yma ymaVar = this.J;
        ska skaVar = ymaVar.M0;
        if (ymaVar.Y0 && ((ymaVar.getSelectedTab() == 11 || ymaVar.getSelectedTab() == 12) && skaVar.a())) {
            z2 = true;
        } else {
            z2 = false;
        }
        g(z2);
        r7 r7Var = ymaVar.p0;
        if (r7Var != null) {
            if (a() && ymaVar.y1.getUserConfig().p()) {
                i2 = 2131232451;
            } else {
                i2 = 2131232505;
            }
            s59 s59Var = r7Var.y;
            if (s59Var != null && r7Var.E != i2) {
                if (z) {
                    r7Var.E = i2;
                    hl.M3(s59Var, i2);
                } else {
                    r7Var.E = i2;
                    s59Var.setImageResource(i2);
                }
            }
        }
        r7 r7Var2 = ymaVar.q0;
        if (r7Var2 != null) {
            if (skaVar != null && skaVar.a() && ymaVar.getSelectedTab() == 11) {
                i = 2131745588;
            } else {
                i = 2131745556;
            }
            r7Var2.setSearchFieldHint(xd6.M0(i, null));
        }
    }
}
