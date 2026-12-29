package defpackage;

import android.os.Bundle;
import android.view.View;
public final class rab implements sg9, lc4 {
    public final sbb a;

    public rab(sbb sbbVar) {
        this.a = sbbVar;
    }

    @Override
    public final void G(int i, float f, float f2, mc4 mc4Var) {
        this.a.B0();
    }

    @Override
    public final boolean f(int i, View view) {
        final sbb sbbVar = this.a;
        ze[] zeVarArr = sbbVar.k0;
        yab yabVar = sbbVar.a0;
        int i2 = yabVar.M;
        if (i >= i2 && i <= yabVar.N) {
            final dc7 dc7Var = ((qbb) sbbVar.C0.get(i - i2)).b;
            if (!dc7Var.K4()) {
                h16 K = h16.K(sbbVar, view);
                K.b(2131232393, fj6.M0(2131742960, null), new Runnable() {
                    @Override
                    public final void run() {
                        byte b = r3;
                        dc7 dc7Var2 = dc7Var;
                        sbb sbbVar2 = sbbVar;
                        switch (b) {
                            case 0:
                                sbbVar2.presentFragment(new je7(dc7Var2));
                                return;
                            default:
                                Bundle bundle = new Bundle();
                                bundle.putLong("chat_id", sbbVar2.b);
                                bundle.putInt("message_id", dc7Var2.j1());
                                bundle.putBoolean("need_remove_previous_same_chat_activity", false);
                                sbbVar2.presentFragment(new yv1(bundle), false);
                                return;
                        }
                    }
                }, false);
                K.b(2131232270, fj6.M0(2131742961, null), new Runnable() {
                    @Override
                    public final void run() {
                        byte b = r3;
                        dc7 dc7Var2 = dc7Var;
                        sbb sbbVar2 = sbbVar;
                        switch (b) {
                            case 0:
                                sbbVar2.presentFragment(new je7(dc7Var2));
                                return;
                            default:
                                Bundle bundle = new Bundle();
                                bundle.putLong("chat_id", sbbVar2.b);
                                bundle.putInt("message_id", dc7Var2.j1());
                                bundle.putBoolean("need_remove_previous_same_chat_activity", false);
                                sbbVar2.presentFragment(new yv1(bundle), false);
                                return;
                        }
                    }
                }, false);
                K.Z(sbbVar.W.c1(view, false));
                K.c0();
                return true;
            }
        } else {
            int i3 = yabVar.Y;
            if (i >= i3 && i <= yabVar.Z) {
                ((mbb) sbbVar.U.get(i - i3)).c(sbbVar.a, sbbVar, zeVarArr, true);
                return true;
            }
            int i4 = yabVar.V;
            if (i >= i4 && i <= yabVar.W) {
                ((mbb) sbbVar.S.get(i - i4)).c(sbbVar.a, sbbVar, zeVarArr, true);
                return true;
            }
            int i5 = yabVar.b0;
            if (i >= i5 && i <= yabVar.c0) {
                ((mbb) sbbVar.T.get(i - i5)).c(sbbVar.a, sbbVar, zeVarArr, true);
                return true;
            }
        }
        return false;
    }

    @Override
    public final void V(float f, int i) {
    }
}
