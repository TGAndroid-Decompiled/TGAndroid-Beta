package defpackage;

import android.content.Context;
import android.text.TextUtils;
import org.telegram.ui.ActionBar.e;
public final class fya extends fda {
    public final m0b M;

    public fya(m0b m0bVar, Context context, e eVar, int i, long j, f6c f6cVar) {
        super(context, eVar, i, j, f6cVar);
        this.M = m0bVar;
    }

    @Override
    public final void b(boolean z) {
        hya hyaVar = this.M.z0;
        hyaVar.setAlpha(1.0f - this.I);
        hyaVar.setPivotX(hyaVar.getWidth() / 2.0f);
        hyaVar.setScaleX(((1.0f - this.I) * 0.2f) + 0.8f);
        hyaVar.setPivotY(cm.M(48.0f));
        hyaVar.setScaleY(((1.0f - this.I) * 0.2f) + 0.8f);
    }

    @Override
    public final boolean f(vk9 vk9Var) {
        boolean z;
        rya ryaVar;
        boolean z2;
        m0b m0bVar = this.M;
        t7 t7Var = m0bVar.e0;
        if (t7Var == null) {
            return false;
        }
        m0bVar.N0 = vk9Var;
        String obj = t7Var.getSearchField().getText().toString();
        if (obj.length() == 0 && m0bVar.N0 == null) {
            z = false;
        } else {
            z = true;
        }
        m0bVar.L0 = z;
        m0bVar.C1(false);
        int i = m0bVar.b0[0].y;
        if (i == 11) {
            yza yzaVar = m0bVar.L;
            if (yzaVar != null) {
                yzaVar.E(m0bVar.N0, obj);
            }
            cm.w1(t7Var.getSearchField());
            return true;
        }
        if (i == 12 && (ryaVar = m0bVar.M) != null) {
            hx1 hx1Var = ryaVar.a;
            zt1 zt1Var = hx1Var.G1;
            if (zt1Var != null) {
                zt1Var.e(vk9Var, true);
            }
            if (TextUtils.isEmpty(hx1Var.L3) && hx1Var.I3 == null) {
                z2 = false;
            } else {
                z2 = true;
            }
            hx1Var.K3 = z2;
            hx1Var.u0 = z2;
            hx1Var.Vc(false);
            hx1Var.yd();
        }
        return true;
    }

    @Override
    public final void h(boolean z) {
        boolean z2;
        int i;
        int i2;
        super.h(z);
        m0b m0bVar = this.M;
        fya fyaVar = m0bVar.A0;
        if (m0bVar.M0 && ((m0bVar.getSelectedTab() == 11 || m0bVar.getSelectedTab() == 12) && fyaVar.a())) {
            z2 = true;
        } else {
            z2 = false;
        }
        g(z2);
        t7 t7Var = m0bVar.d0;
        if (t7Var != null) {
            if (a() && m0bVar.i1.getUserConfig().p()) {
                i2 = 2131232457;
            } else {
                i2 = 2131232516;
            }
            ei9 ei9Var = t7Var.y;
            if (ei9Var != null && t7Var.H != i2) {
                if (z) {
                    t7Var.H = i2;
                    cm.O3(ei9Var, i2);
                } else {
                    t7Var.H = i2;
                    ei9Var.setImageResource(i2);
                }
            }
        }
        t7 t7Var2 = m0bVar.e0;
        if (t7Var2 != null) {
            if (fyaVar != null && fyaVar.a() && m0bVar.getSelectedTab() == 11) {
                i = 2131745472;
            } else {
                i = 2131745440;
            }
            t7Var2.setSearchFieldHint(on6.M0(i, null));
        }
    }
}
