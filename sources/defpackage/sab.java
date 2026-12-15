package defpackage;

import android.os.Bundle;
import android.view.View;
public final class sab implements wf9, qb4 {
    public final vbb a;

    public sab(vbb vbbVar) {
        this.a = vbbVar;
    }

    @Override
    public final boolean c(int i, View view) {
        final vbb vbbVar = this.a;
        de[] deVarArr = vbbVar.h0;
        abb abbVar = vbbVar.X;
        int i2 = abbVar.J;
        if (i >= i2 && i <= abbVar.K) {
            final db7 db7Var = ((sbb) vbbVar.z0.get(i - i2)).b;
            if (!db7Var.y4()) {
                v06 K = v06.K(vbbVar, view);
                K.b(2131232388, ki6.M0(2131743104, null), new Runnable() {
                    @Override
                    public final void run() {
                        byte b = r3;
                        db7 db7Var2 = db7Var;
                        vbb vbbVar2 = vbbVar;
                        switch (b) {
                            case 0:
                                vbbVar2.presentFragment(new od7(db7Var2));
                                return;
                            default:
                                Bundle bundle = new Bundle();
                                bundle.putLong("chat_id", vbbVar2.b);
                                bundle.putInt("message_id", db7Var2.f1());
                                bundle.putBoolean("need_remove_previous_same_chat_activity", false);
                                vbbVar2.presentFragment(new gw1(bundle), false);
                                return;
                        }
                    }
                }, false);
                K.b(2131232265, ki6.M0(2131743105, null), new Runnable() {
                    @Override
                    public final void run() {
                        byte b = r3;
                        db7 db7Var2 = db7Var;
                        vbb vbbVar2 = vbbVar;
                        switch (b) {
                            case 0:
                                vbbVar2.presentFragment(new od7(db7Var2));
                                return;
                            default:
                                Bundle bundle = new Bundle();
                                bundle.putLong("chat_id", vbbVar2.b);
                                bundle.putInt("message_id", db7Var2.f1());
                                bundle.putBoolean("need_remove_previous_same_chat_activity", false);
                                vbbVar2.presentFragment(new gw1(bundle), false);
                                return;
                        }
                    }
                }, false);
                K.Z(vbbVar.T.b1(view, false));
                K.c0();
                return true;
            }
        } else {
            int i3 = abbVar.V;
            if (i >= i3 && i <= abbVar.W) {
                ((obb) vbbVar.R.get(i - i3)).c(vbbVar.a, vbbVar, deVarArr, true);
                return true;
            }
            int i4 = abbVar.S;
            if (i >= i4 && i <= abbVar.T) {
                ((obb) vbbVar.P.get(i - i4)).c(vbbVar.a, vbbVar, deVarArr, true);
                return true;
            }
            int i5 = abbVar.Y;
            if (i >= i5 && i <= abbVar.Z) {
                ((obb) vbbVar.Q.get(i - i5)).c(vbbVar.a, vbbVar, deVarArr, true);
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
