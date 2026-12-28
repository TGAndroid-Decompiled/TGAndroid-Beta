package defpackage;

import org.telegram.ui.ActionBar.e;
public abstract class gs0 {
    public static void a(e eVar, int i, qzc qzcVar) {
        if (eVar != null && qzcVar != null) {
            String r = n6f.r(qzcVar);
            if (qzcVar.bot && qzcVar.bot_can_edit) {
                String M0 = ki6.M0(2131753006, null);
                String M02 = ki6.M0(2131748816, null);
                fs0 fs0Var = new fs0(i, qzcVar, (byte) 0);
                z35 z35Var = z35.r2;
                bl2 bl2Var = new bl2((byte) 14, false);
                bl2Var.c = M0;
                bl2Var.d = M02;
                bl2Var.b = fs0Var;
                z35.b1(eVar, false, null, bl2Var);
                return;
            }
            u41.b0(eVar).t(nm.X2(ki6.a0(null, null, 2131753007, r)), null).j();
        }
    }
}
