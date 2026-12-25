package defpackage;

import android.os.Bundle;
import android.view.View;
public final class kjb implements kn9, fg4 {
    public final mkb a;

    public kjb(mkb mkbVar) {
        this.a = mkbVar;
    }

    @Override
    public final boolean d(int i, View view) {
        final mkb mkbVar = this.a;
        ef[] efVarArr = mkbVar.k0;
        sjb sjbVar = mkbVar.a0;
        int i2 = sjbVar.M;
        if (i >= i2 && i <= sjbVar.N) {
            final qh7 qh7Var = ((kkb) mkbVar.C0.get(i - i2)).b;
            if (!qh7Var.I4()) {
                d76 K = d76.K(mkbVar, view);
                K.b(2131232393, uo6.M0(2131742995, null), new Runnable() {
                    @Override
                    public final void run() {
                        byte b = r3;
                        qh7 qh7Var2 = qh7Var;
                        mkb mkbVar2 = mkbVar;
                        switch (b) {
                            case 0:
                                mkbVar2.presentFragment(new bk7(qh7Var2));
                                return;
                            default:
                                Bundle bundle = new Bundle();
                                bundle.putLong("chat_id", mkbVar2.b);
                                bundle.putInt("message_id", qh7Var2.i1());
                                bundle.putBoolean("need_remove_previous_same_chat_activity", false);
                                mkbVar2.presentFragment(new wx1(bundle), false);
                                return;
                        }
                    }
                }, false);
                K.b(2131232270, uo6.M0(2131742996, null), new Runnable() {
                    @Override
                    public final void run() {
                        byte b = r3;
                        qh7 qh7Var2 = qh7Var;
                        mkb mkbVar2 = mkbVar;
                        switch (b) {
                            case 0:
                                mkbVar2.presentFragment(new bk7(qh7Var2));
                                return;
                            default:
                                Bundle bundle = new Bundle();
                                bundle.putLong("chat_id", mkbVar2.b);
                                bundle.putInt("message_id", qh7Var2.i1());
                                bundle.putBoolean("need_remove_previous_same_chat_activity", false);
                                mkbVar2.presentFragment(new wx1(bundle), false);
                                return;
                        }
                    }
                }, false);
                K.Z(mkbVar.W.c1(view, false));
                K.c0();
                return true;
            }
        } else {
            int i3 = sjbVar.Y;
            if (i >= i3 && i <= sjbVar.Z) {
                ((gkb) mkbVar.U.get(i - i3)).c(mkbVar.a, mkbVar, efVarArr, true);
                return true;
            }
            int i4 = sjbVar.V;
            if (i >= i4 && i <= sjbVar.W) {
                ((gkb) mkbVar.S.get(i - i4)).c(mkbVar.a, mkbVar, efVarArr, true);
                return true;
            }
            int i5 = sjbVar.b0;
            if (i >= i5 && i <= sjbVar.c0) {
                ((gkb) mkbVar.T.get(i - i5)).c(mkbVar.a, mkbVar, efVarArr, true);
                return true;
            }
        }
        return false;
    }

    @Override
    public final void w(int i, float f, float f2, gg4 gg4Var) {
        this.a.B0();
    }

    @Override
    public final void u0(float f, int i) {
    }
}
