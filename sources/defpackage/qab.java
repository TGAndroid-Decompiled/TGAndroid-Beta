package defpackage;

import android.os.Bundle;
import android.view.View;
public final class qab implements uf9, qb4 {
    public final tbb a;

    public qab(tbb tbbVar) {
        this.a = tbbVar;
    }

    @Override
    public final boolean c(int i, View view) {
        final tbb tbbVar = this.a;
        de[] deVarArr = tbbVar.h0;
        yab yabVar = tbbVar.X;
        int i2 = yabVar.J;
        if (i >= i2 && i <= yabVar.K) {
            final bb7 bb7Var = ((qbb) tbbVar.z0.get(i - i2)).b;
            if (!bb7Var.y4()) {
                t06 K = t06.K(tbbVar, view);
                K.b(2131232388, ii6.M0(2131743104, null), new Runnable() {
                    @Override
                    public final void run() {
                        byte b = r3;
                        bb7 bb7Var2 = bb7Var;
                        tbb tbbVar2 = tbbVar;
                        switch (b) {
                            case 0:
                                tbbVar2.presentFragment(new md7(bb7Var2));
                                return;
                            default:
                                Bundle bundle = new Bundle();
                                bundle.putLong("chat_id", tbbVar2.b);
                                bundle.putInt("message_id", bb7Var2.f1());
                                bundle.putBoolean("need_remove_previous_same_chat_activity", false);
                                tbbVar2.presentFragment(new gw1(bundle), false);
                                return;
                        }
                    }
                }, false);
                K.b(2131232265, ii6.M0(2131743105, null), new Runnable() {
                    @Override
                    public final void run() {
                        byte b = r3;
                        bb7 bb7Var2 = bb7Var;
                        tbb tbbVar2 = tbbVar;
                        switch (b) {
                            case 0:
                                tbbVar2.presentFragment(new md7(bb7Var2));
                                return;
                            default:
                                Bundle bundle = new Bundle();
                                bundle.putLong("chat_id", tbbVar2.b);
                                bundle.putInt("message_id", bb7Var2.f1());
                                bundle.putBoolean("need_remove_previous_same_chat_activity", false);
                                tbbVar2.presentFragment(new gw1(bundle), false);
                                return;
                        }
                    }
                }, false);
                K.Z(tbbVar.T.b1(view, false));
                K.c0();
                return true;
            }
        } else {
            int i3 = yabVar.V;
            if (i >= i3 && i <= yabVar.W) {
                ((mbb) tbbVar.R.get(i - i3)).c(tbbVar.a, tbbVar, deVarArr, true);
                return true;
            }
            int i4 = yabVar.S;
            if (i >= i4 && i <= yabVar.T) {
                ((mbb) tbbVar.P.get(i - i4)).c(tbbVar.a, tbbVar, deVarArr, true);
                return true;
            }
            int i5 = yabVar.Y;
            if (i >= i5 && i <= yabVar.Z) {
                ((mbb) tbbVar.Q.get(i - i5)).c(tbbVar.a, tbbVar, deVarArr, true);
                return true;
            }
        }
        return false;
    }

    @Override
    public final void u(int i, float f, float f2, rb4 rb4Var) {
        this.a.u0();
    }

    @Override
    public final void E(float f, int i) {
    }
}
