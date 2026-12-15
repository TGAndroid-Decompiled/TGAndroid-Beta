package defpackage;

import android.os.Bundle;
import android.view.View;
public final class pab implements tf9, pb4 {
    public final sbb a;

    public pab(sbb sbbVar) {
        this.a = sbbVar;
    }

    @Override
    public final boolean c(int i, View view) {
        final sbb sbbVar = this.a;
        de[] deVarArr = sbbVar.h0;
        xab xabVar = sbbVar.X;
        int i2 = xabVar.J;
        if (i >= i2 && i <= xabVar.K) {
            final ab7 ab7Var = ((pbb) sbbVar.z0.get(i - i2)).b;
            if (!ab7Var.y4()) {
                s06 K = s06.K(sbbVar, view);
                K.b(2131232388, hi6.M0(2131743104, null), new Runnable() {
                    @Override
                    public final void run() {
                        byte b = r3;
                        ab7 ab7Var2 = ab7Var;
                        sbb sbbVar2 = sbbVar;
                        switch (b) {
                            case 0:
                                sbbVar2.presentFragment(new ld7(ab7Var2));
                                return;
                            default:
                                Bundle bundle = new Bundle();
                                bundle.putLong("chat_id", sbbVar2.b);
                                bundle.putInt("message_id", ab7Var2.f1());
                                bundle.putBoolean("need_remove_previous_same_chat_activity", false);
                                sbbVar2.presentFragment(new gw1(bundle), false);
                                return;
                        }
                    }
                }, false);
                K.b(2131232265, hi6.M0(2131743105, null), new Runnable() {
                    @Override
                    public final void run() {
                        byte b = r3;
                        ab7 ab7Var2 = ab7Var;
                        sbb sbbVar2 = sbbVar;
                        switch (b) {
                            case 0:
                                sbbVar2.presentFragment(new ld7(ab7Var2));
                                return;
                            default:
                                Bundle bundle = new Bundle();
                                bundle.putLong("chat_id", sbbVar2.b);
                                bundle.putInt("message_id", ab7Var2.f1());
                                bundle.putBoolean("need_remove_previous_same_chat_activity", false);
                                sbbVar2.presentFragment(new gw1(bundle), false);
                                return;
                        }
                    }
                }, false);
                K.Z(sbbVar.T.b1(view, false));
                K.c0();
                return true;
            }
        } else {
            int i3 = xabVar.V;
            if (i >= i3 && i <= xabVar.W) {
                ((lbb) sbbVar.R.get(i - i3)).c(sbbVar.a, sbbVar, deVarArr, true);
                return true;
            }
            int i4 = xabVar.S;
            if (i >= i4 && i <= xabVar.T) {
                ((lbb) sbbVar.P.get(i - i4)).c(sbbVar.a, sbbVar, deVarArr, true);
                return true;
            }
            int i5 = xabVar.Y;
            if (i >= i5 && i <= xabVar.Z) {
                ((lbb) sbbVar.Q.get(i - i5)).c(sbbVar.a, sbbVar, deVarArr, true);
                return true;
            }
        }
        return false;
    }

    @Override
    public final void u(int i, float f, float f2, qb4 qb4Var) {
        this.a.u0();
    }

    @Override
    public final void E(float f, int i) {
    }
}
