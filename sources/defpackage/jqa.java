package defpackage;

import android.content.Context;
import android.text.TextUtils;
import org.telegram.ui.ActionBar.e;
public final class jqa extends m5a {
    public final rsa J;

    public jqa(rsa rsaVar, Context context, e eVar, int i, long j, ayb aybVar) {
        super(context, eVar, i, j, aybVar);
        this.J = rsaVar;
    }

    @Override
    public final void b(boolean z) {
        mqa mqaVar = this.J.L0;
        mqaVar.setAlpha(1.0f - this.F);
        mqaVar.setPivotX(mqaVar.getWidth() / 2.0f);
        mqaVar.setScaleX(((1.0f - this.F) * 0.2f) + 0.8f);
        mqaVar.setPivotY(bm.M(48.0f));
        mqaVar.setScaleY(((1.0f - this.F) * 0.2f) + 0.8f);
    }

    @Override
    public final boolean f(yd9 yd9Var) {
        boolean z;
        xqa xqaVar;
        boolean z2;
        rsa rsaVar = this.J;
        t7 t7Var = rsaVar.q0;
        if (t7Var == null) {
            return false;
        }
        rsaVar.Z0 = yd9Var;
        String obj = t7Var.getSearchField().getText().toString();
        if (obj.length() == 0 && rsaVar.Z0 == null) {
            z = false;
        } else {
            z = true;
        }
        rsaVar.X0 = z;
        rsaVar.E1(false);
        int i = rsaVar.n0[0].F;
        if (i == 11) {
            dsa dsaVar = rsaVar.V;
            if (dsaVar != null) {
                dsaVar.E(rsaVar.Z0, obj);
            }
            bm.w1(t7Var.getSearchField());
            return true;
        }
        if (i == 12 && (xqaVar = rsaVar.W) != null) {
            ow1 ow1Var = xqaVar.a;
            ht1 ht1Var = ow1Var.D1;
            if (ht1Var != null) {
                ht1Var.e(yd9Var, true);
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
        rsa rsaVar = this.J;
        jqa jqaVar = rsaVar.M0;
        if (rsaVar.Y0 && ((rsaVar.getSelectedTab() == 11 || rsaVar.getSelectedTab() == 12) && jqaVar.a())) {
            z2 = true;
        } else {
            z2 = false;
        }
        g(z2);
        t7 t7Var = rsaVar.p0;
        if (t7Var != null) {
            if (a() && rsaVar.y1.getUserConfig().p()) {
                i2 = 2131232453;
            } else {
                i2 = 2131232512;
            }
            hb9 hb9Var = t7Var.y;
            if (hb9Var != null && t7Var.E != i2) {
                if (z) {
                    t7Var.E = i2;
                    bm.O3(hb9Var, i2);
                } else {
                    t7Var.E = i2;
                    hb9Var.setImageResource(i2);
                }
            }
        }
        t7 t7Var2 = rsaVar.q0;
        if (t7Var2 != null) {
            if (jqaVar != null && jqaVar.a() && rsaVar.getSelectedTab() == 11) {
                i = 2131745508;
            } else {
                i = 2131745476;
            }
            t7Var2.setSearchFieldHint(ii6.M0(i, null));
        }
    }
}
