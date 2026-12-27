package defpackage;

import android.os.Bundle;
import android.view.View;
public final class ckb implements eo9, ag4 {
    public final elb a;

    public ckb(elb elbVar) {
        this.a = elbVar;
    }

    @Override
    public final void P(int i, float f, float f2, bg4 bg4Var) {
        this.a.B0();
    }

    @Override
    public final boolean e(int i, View view) {
        final elb elbVar = this.a;
        df[] dfVarArr = elbVar.k0;
        kkb kkbVar = elbVar.a0;
        int i2 = kkbVar.M;
        if (i >= i2 && i <= kkbVar.N) {
            final vh7 vh7Var = ((clb) elbVar.C0.get(i - i2)).b;
            if (!vh7Var.I4()) {
                y66 K = y66.K(elbVar, view);
                K.b(2131232393, qo6.M0(2131742995, null), new Runnable() {
                    @Override
                    public final void run() {
                        byte b = r3;
                        vh7 vh7Var2 = vh7Var;
                        elb elbVar2 = elbVar;
                        switch (b) {
                            case 0:
                                elbVar2.presentFragment(new gk7(vh7Var2));
                                return;
                            default:
                                Bundle bundle = new Bundle();
                                bundle.putLong("chat_id", elbVar2.b);
                                bundle.putInt("message_id", vh7Var2.i1());
                                bundle.putBoolean("need_remove_previous_same_chat_activity", false);
                                elbVar2.presentFragment(new rx1(bundle), false);
                                return;
                        }
                    }
                }, false);
                K.b(2131232270, qo6.M0(2131742996, null), new Runnable() {
                    @Override
                    public final void run() {
                        byte b = r3;
                        vh7 vh7Var2 = vh7Var;
                        elb elbVar2 = elbVar;
                        switch (b) {
                            case 0:
                                elbVar2.presentFragment(new gk7(vh7Var2));
                                return;
                            default:
                                Bundle bundle = new Bundle();
                                bundle.putLong("chat_id", elbVar2.b);
                                bundle.putInt("message_id", vh7Var2.i1());
                                bundle.putBoolean("need_remove_previous_same_chat_activity", false);
                                elbVar2.presentFragment(new rx1(bundle), false);
                                return;
                        }
                    }
                }, false);
                K.Z(elbVar.W.c1(view, false));
                K.c0();
                return true;
            }
        } else {
            int i3 = kkbVar.Y;
            if (i >= i3 && i <= kkbVar.Z) {
                ((ykb) elbVar.U.get(i - i3)).c(elbVar.a, elbVar, dfVarArr, true);
                return true;
            }
            int i4 = kkbVar.V;
            if (i >= i4 && i <= kkbVar.W) {
                ((ykb) elbVar.S.get(i - i4)).c(elbVar.a, elbVar, dfVarArr, true);
                return true;
            }
            int i5 = kkbVar.b0;
            if (i >= i5 && i <= kkbVar.c0) {
                ((ykb) elbVar.T.get(i - i5)).c(elbVar.a, elbVar, dfVarArr, true);
                return true;
            }
        }
        return false;
    }

    @Override
    public final void e0(float f, int i) {
    }
}
