package defpackage;

import android.content.Context;
import android.text.TextUtils;
import org.telegram.ui.ActionBar.e;
public final class tja extends iz9 {
    public final zla J;

    public tja(zla zlaVar, Context context, e eVar, int i, long j, wqb wqbVar) {
        super(context, eVar, i, j, wqbVar);
        this.J = zlaVar;
    }

    @Override
    public final void b(boolean z) {
        wja wjaVar = this.J.L0;
        wjaVar.setAlpha(1.0f - this.F);
        wjaVar.setPivotX(wjaVar.getWidth() / 2.0f);
        wjaVar.setScaleX(((1.0f - this.F) * 0.2f) + 0.8f);
        wjaVar.setPivotY(hm.L(48.0f));
        wjaVar.setScaleY(((1.0f - this.F) * 0.2f) + 0.8f);
    }

    @Override
    public final boolean f(l79 l79Var) {
        boolean z;
        hka hkaVar;
        boolean z2;
        zla zlaVar = this.J;
        r7 r7Var = zlaVar.q0;
        if (r7Var == null) {
            return false;
        }
        zlaVar.Z0 = l79Var;
        String obj = r7Var.getSearchField().getText().toString();
        if (obj.length() == 0 && zlaVar.Z0 == null) {
            z = false;
        } else {
            z = true;
        }
        zlaVar.X0 = z;
        zlaVar.z1(false);
        int i = zlaVar.n0[0].F;
        if (i == 11) {
            lla llaVar = zlaVar.V;
            if (llaVar != null) {
                llaVar.E(zlaVar.Z0, obj);
            }
            hm.t1(r7Var.getSearchField());
            return true;
        }
        if (i == 12 && (hkaVar = zlaVar.W) != null) {
            gw1 gw1Var = hkaVar.a;
            zs1 zs1Var = gw1Var.D1;
            if (zs1Var != null) {
                zs1Var.e(l79Var, true);
            }
            if (TextUtils.isEmpty(gw1Var.I3) && gw1Var.F3 == null) {
                z2 = false;
            } else {
                z2 = true;
            }
            gw1Var.H3 = z2;
            gw1Var.r0 = z2;
            gw1Var.Qc(false);
            gw1Var.rd();
        }
        return true;
    }

    @Override
    public final void h(boolean z) {
        boolean z2;
        int i;
        int i2;
        super.h(z);
        zla zlaVar = this.J;
        tja tjaVar = zlaVar.M0;
        if (zlaVar.Y0 && ((zlaVar.getSelectedTab() == 11 || zlaVar.getSelectedTab() == 12) && tjaVar.a())) {
            z2 = true;
        } else {
            z2 = false;
        }
        g(z2);
        r7 r7Var = zlaVar.p0;
        if (r7Var != null) {
            if (a() && zlaVar.y1.getUserConfig().p()) {
                i2 = 2131232449;
            } else {
                i2 = 2131232503;
            }
            t49 t49Var = r7Var.y;
            if (t49Var != null && r7Var.E != i2) {
                if (z) {
                    r7Var.E = i2;
                    hm.L3(t49Var, i2);
                } else {
                    r7Var.E = i2;
                    t49Var.setImageResource(i2);
                }
            }
        }
        r7 r7Var2 = zlaVar.q0;
        if (r7Var2 != null) {
            if (tjaVar != null && tjaVar.a() && zlaVar.getSelectedTab() == 11) {
                i = 2131745564;
            } else {
                i = 2131745532;
            }
            r7Var2.setSearchFieldHint(nd6.M0(i, null));
        }
    }
}
