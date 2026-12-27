package defpackage;

import android.content.Context;
import android.text.TextUtils;
import org.telegram.ui.ActionBar.e;
public final class nza extends mea {
    public final s1b M;

    public nza(s1b s1bVar, Context context, e eVar, int i, long j, krd krdVar) {
        super(context, eVar, i, j, krdVar);
        this.M = s1bVar;
    }

    @Override
    public final void b(boolean z) {
        pza pzaVar = this.M.z0;
        pzaVar.setAlpha(1.0f - this.I);
        pzaVar.setPivotX(pzaVar.getWidth() / 2.0f);
        pzaVar.setScaleX(((1.0f - this.I) * 0.2f) + 0.8f);
        pzaVar.setPivotY(an.M(48.0f));
        pzaVar.setScaleY(((1.0f - this.I) * 0.2f) + 0.8f);
    }

    @Override
    public final boolean f(jm9 jm9Var) {
        boolean z;
        a0b a0bVar;
        boolean z2;
        s1b s1bVar = this.M;
        t7 t7Var = s1bVar.e0;
        if (t7Var == null) {
            return false;
        }
        s1bVar.N0 = jm9Var;
        String obj = t7Var.getSearchField().getText().toString();
        if (obj.length() == 0 && s1bVar.N0 == null) {
            z = false;
        } else {
            z = true;
        }
        s1bVar.L0 = z;
        s1bVar.D1(false);
        int i = s1bVar.b0[0].y;
        if (i == 11) {
            e1b e1bVar = s1bVar.L;
            if (e1bVar != null) {
                e1bVar.E(s1bVar.N0, obj);
            }
            an.x1(t7Var.getSearchField());
            return true;
        }
        if (i == 12 && (a0bVar = s1bVar.M) != null) {
            zx1 zx1Var = a0bVar.a;
            pu1 pu1Var = zx1Var.H1;
            if (pu1Var != null) {
                pu1Var.e(jm9Var, true);
            }
            if (TextUtils.isEmpty(zx1Var.M3) && zx1Var.J3 == null) {
                z2 = false;
            } else {
                z2 = true;
            }
            zx1Var.L3 = z2;
            zx1Var.v0 = z2;
            zx1Var.fd(false);
            zx1Var.Jd();
        }
        return true;
    }

    @Override
    public final void h(boolean z) {
        boolean z2;
        int i;
        int i2;
        super.h(z);
        s1b s1bVar = this.M;
        nza nzaVar = s1bVar.A0;
        if (s1bVar.M0 && ((s1bVar.getSelectedTab() == 11 || s1bVar.getSelectedTab() == 12) && nzaVar.a())) {
            z2 = true;
        } else {
            z2 = false;
        }
        g(z2);
        t7 t7Var = s1bVar.d0;
        if (t7Var != null) {
            if (a() && s1bVar.k1.getUserConfig().p()) {
                i2 = 2131232458;
            } else {
                i2 = 2131232517;
            }
            tj9 tj9Var = t7Var.y;
            if (tj9Var != null && t7Var.H != i2) {
                if (z) {
                    t7Var.H = i2;
                    an.Q3(tj9Var, i2);
                } else {
                    t7Var.H = i2;
                    tj9Var.setImageResource(i2);
                }
            }
        }
        t7 t7Var2 = s1bVar.e0;
        if (t7Var2 != null) {
            if (nzaVar != null && nzaVar.a() && s1bVar.getSelectedTab() == 11) {
                i = 2131745430;
            } else {
                i = 2131745398;
            }
            t7Var2.setSearchFieldHint(qo6.M0(i, null));
        }
    }
}
