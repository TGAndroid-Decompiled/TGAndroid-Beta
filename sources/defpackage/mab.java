package defpackage;

import android.os.Bundle;
import android.view.View;
public final class mab implements qf9, nb4 {
    public final pbb a;

    public mab(pbb pbbVar) {
        this.a = pbbVar;
    }

    @Override
    public final boolean c(int i, View view) {
        final pbb pbbVar = this.a;
        de[] deVarArr = pbbVar.h0;
        uab uabVar = pbbVar.X;
        int i2 = uabVar.J;
        if (i >= i2 && i <= uabVar.K) {
            final xa7 xa7Var = ((mbb) pbbVar.z0.get(i - i2)).b;
            if (!xa7Var.y4()) {
                q06 K = q06.K(pbbVar, view);
                K.b(2131232388, fi6.M0(2131743104, null), new Runnable() {
                    @Override
                    public final void run() {
                        byte b = r3;
                        xa7 xa7Var2 = xa7Var;
                        pbb pbbVar2 = pbbVar;
                        switch (b) {
                            case 0:
                                pbbVar2.presentFragment(new id7(xa7Var2));
                                return;
                            default:
                                Bundle bundle = new Bundle();
                                bundle.putLong("chat_id", pbbVar2.b);
                                bundle.putInt("message_id", xa7Var2.f1());
                                bundle.putBoolean("need_remove_previous_same_chat_activity", false);
                                pbbVar2.presentFragment(new gw1(bundle), false);
                                return;
                        }
                    }
                }, false);
                K.b(2131232265, fi6.M0(2131743105, null), new Runnable() {
                    @Override
                    public final void run() {
                        byte b = r3;
                        xa7 xa7Var2 = xa7Var;
                        pbb pbbVar2 = pbbVar;
                        switch (b) {
                            case 0:
                                pbbVar2.presentFragment(new id7(xa7Var2));
                                return;
                            default:
                                Bundle bundle = new Bundle();
                                bundle.putLong("chat_id", pbbVar2.b);
                                bundle.putInt("message_id", xa7Var2.f1());
                                bundle.putBoolean("need_remove_previous_same_chat_activity", false);
                                pbbVar2.presentFragment(new gw1(bundle), false);
                                return;
                        }
                    }
                }, false);
                K.Z(pbbVar.T.b1(view, false));
                K.c0();
                return true;
            }
        } else {
            int i3 = uabVar.V;
            if (i >= i3 && i <= uabVar.W) {
                ((ibb) pbbVar.R.get(i - i3)).c(pbbVar.a, pbbVar, deVarArr, true);
                return true;
            }
            int i4 = uabVar.S;
            if (i >= i4 && i <= uabVar.T) {
                ((ibb) pbbVar.P.get(i - i4)).c(pbbVar.a, pbbVar, deVarArr, true);
                return true;
            }
            int i5 = uabVar.Y;
            if (i >= i5 && i <= uabVar.Z) {
                ((ibb) pbbVar.Q.get(i - i5)).c(pbbVar.a, pbbVar, deVarArr, true);
                return true;
            }
        }
        return false;
    }

    @Override
    public final void w(int i, float f, float f2, ob4 ob4Var) {
        this.a.u0();
    }

    @Override
    public final void F(float f, int i) {
    }
}
