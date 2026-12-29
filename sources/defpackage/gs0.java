package defpackage;

import org.telegram.ui.ActionBar.e;
public abstract class gs0 {
    public static void a(e eVar, int i, k2d k2dVar) {
        if (eVar != null && k2dVar != null) {
            String r = faf.r(k2dVar);
            if (k2dVar.bot && k2dVar.bot_can_edit) {
                String M0 = fj6.M0(2131753006, null);
                String M02 = fj6.M0(2131748816, null);
                fs0 fs0Var = new fs0(i, k2dVar, (byte) 0);
                a45 a45Var = a45.r2;
                cl2 cl2Var = new cl2((byte) 14, false);
                cl2Var.c = M0;
                cl2Var.d = M02;
                cl2Var.b = fs0Var;
                a45.b1(eVar, false, null, cl2Var);
                return;
            }
            v41.b0(eVar).t(nm.X2(fj6.a0(null, null, 2131753007, r)), null).j();
        }
    }
}
