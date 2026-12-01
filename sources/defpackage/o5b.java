package defpackage;

import android.os.Bundle;
import android.view.View;
public final class o5b implements gb9, y94 {
    public final s6b a;

    public o5b(s6b s6bVar) {
        this.a = s6bVar;
    }

    @Override
    public final boolean c(int i, View view) {
        final s6b s6bVar = this.a;
        hd[] hdVarArr = s6bVar.h0;
        x5b x5bVar = s6bVar.X;
        int i2 = x5bVar.J;
        if (i >= i2 && i <= x5bVar.K) {
            final z77 z77Var = ((p6b) s6bVar.z0.get(i - i2)).b;
            if (!z77Var.w4()) {
                hx5 K = hx5.K(s6bVar, view);
                K.b(2131232386, ue6.M0(2131743193, null), new Runnable() {
                    @Override
                    public final void run() {
                        byte b = r3;
                        z77 z77Var2 = z77Var;
                        s6b s6bVar2 = s6bVar;
                        switch (b) {
                            case 0:
                                s6bVar2.presentFragment(new ia7(z77Var2));
                                return;
                            default:
                                Bundle bundle = new Bundle();
                                bundle.putLong("chat_id", s6bVar2.b);
                                bundle.putInt("message_id", z77Var2.e1());
                                bundle.putBoolean("need_remove_previous_same_chat_activity", false);
                                s6bVar2.presentFragment(new ov1(bundle), false);
                                return;
                        }
                    }
                }, false);
                K.b(2131232263, ue6.M0(2131743194, null), new Runnable() {
                    @Override
                    public final void run() {
                        byte b = r3;
                        z77 z77Var2 = z77Var;
                        s6b s6bVar2 = s6bVar;
                        switch (b) {
                            case 0:
                                s6bVar2.presentFragment(new ia7(z77Var2));
                                return;
                            default:
                                Bundle bundle = new Bundle();
                                bundle.putLong("chat_id", s6bVar2.b);
                                bundle.putInt("message_id", z77Var2.e1());
                                bundle.putBoolean("need_remove_previous_same_chat_activity", false);
                                s6bVar2.presentFragment(new ov1(bundle), false);
                                return;
                        }
                    }
                }, false);
                K.Z(s6bVar.T.Z0(view, false));
                K.c0();
                return true;
            }
        } else {
            int i3 = x5bVar.V;
            if (i >= i3 && i <= x5bVar.W) {
                ((l6b) s6bVar.R.get(i - i3)).c(s6bVar.a, s6bVar, hdVarArr, true);
                return true;
            }
            int i4 = x5bVar.S;
            if (i >= i4 && i <= x5bVar.T) {
                ((l6b) s6bVar.P.get(i - i4)).c(s6bVar.a, s6bVar, hdVarArr, true);
                return true;
            }
            int i5 = x5bVar.Y;
            if (i >= i5 && i <= x5bVar.Z) {
                ((l6b) s6bVar.Q.get(i - i5)).c(s6bVar.a, s6bVar, hdVarArr, true);
                return true;
            }
        }
        return false;
    }

    @Override
    public final void v(int i, float f, float f2, z94 z94Var) {
        this.a.s0();
    }

    @Override
    public final void D(float f, int i) {
    }
}
