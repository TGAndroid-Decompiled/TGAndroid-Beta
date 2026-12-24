package defpackage;

import android.content.Context;
import android.text.TextUtils;
import org.telegram.ui.ActionBar.e;
public final class fsa extends k7a {
    public final kua J;

    public fsa(kua kuaVar, Context context, e eVar, int i, long j, k0c k0cVar) {
        super(context, eVar, i, j, k0cVar);
        this.J = kuaVar;
    }

    @Override
    public final void b(boolean z) {
        hsa hsaVar = this.J.w0;
        hsaVar.setAlpha(1.0f - this.F);
        hsaVar.setPivotX(hsaVar.getWidth() / 2.0f);
        hsaVar.setScaleX(((1.0f - this.F) * 0.2f) + 0.8f);
        hsaVar.setPivotY(bm.M(48.0f));
        hsaVar.setScaleY(((1.0f - this.F) * 0.2f) + 0.8f);
    }

    @Override
    public final boolean f(vf9 vf9Var) {
        boolean z;
        rsa rsaVar;
        boolean z2;
        kua kuaVar = this.J;
        t7 t7Var = kuaVar.b0;
        if (t7Var == null) {
            return false;
        }
        kuaVar.K0 = vf9Var;
        String obj = t7Var.getSearchField().getText().toString();
        if (obj.length() == 0 && kuaVar.K0 == null) {
            z = false;
        } else {
            z = true;
        }
        kuaVar.I0 = z;
        kuaVar.D1(false);
        int i = kuaVar.V[0].y;
        if (i == 11) {
            wta wtaVar = kuaVar.I;
            if (wtaVar != null) {
                wtaVar.E(kuaVar.K0, obj);
            }
            bm.x1(t7Var.getSearchField());
            return true;
        }
        if (i == 12 && (rsaVar = kuaVar.J) != null) {
            hw1 hw1Var = rsaVar.a;
            at1 at1Var = hw1Var.E1;
            if (at1Var != null) {
                at1Var.e(vf9Var, true);
            }
            if (TextUtils.isEmpty(hw1Var.J3) && hw1Var.G3 == null) {
                z2 = false;
            } else {
                z2 = true;
            }
            hw1Var.I3 = z2;
            hw1Var.s0 = z2;
            hw1Var.Sc(false);
            hw1Var.vd();
        }
        return true;
    }

    @Override
    public final void h(boolean z) {
        boolean z2;
        int i;
        int i2;
        super.h(z);
        kua kuaVar = this.J;
        fsa fsaVar = kuaVar.x0;
        if (kuaVar.J0 && ((kuaVar.getSelectedTab() == 11 || kuaVar.getSelectedTab() == 12) && fsaVar.a())) {
            z2 = true;
        } else {
            z2 = false;
        }
        g(z2);
        t7 t7Var = kuaVar.a0;
        if (t7Var != null) {
            if (a() && kuaVar.h1.getUserConfig().p()) {
                i2 = 2131232457;
            } else {
                i2 = 2131232516;
            }
            fd9 fd9Var = t7Var.y;
            if (fd9Var != null && t7Var.E != i2) {
                if (z) {
                    t7Var.E = i2;
                    bm.P3(fd9Var, i2);
                } else {
                    t7Var.E = i2;
                    fd9Var.setImageResource(i2);
                }
            }
        }
        t7 t7Var2 = kuaVar.b0;
        if (t7Var2 != null) {
            if (fsaVar != null && fsaVar.a() && kuaVar.getSelectedTab() == 11) {
                i = 2131745458;
            } else {
                i = 2131745426;
            }
            t7Var2.setSearchFieldHint(wi6.M0(i, null));
        }
    }
}
