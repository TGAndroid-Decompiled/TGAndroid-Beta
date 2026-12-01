package defpackage;

import android.os.Bundle;
import android.view.View;
public final class s5b implements kb9, y94 {
    public final w6b a;

    public s5b(w6b w6bVar) {
        this.a = w6bVar;
    }

    @Override
    public final boolean c(int i, View view) {
        final w6b w6bVar = this.a;
        hd[] hdVarArr = w6bVar.h0;
        b6b b6bVar = w6bVar.X;
        int i2 = b6bVar.J;
        if (i >= i2 && i <= b6bVar.K) {
            final z77 z77Var = ((t6b) w6bVar.z0.get(i - i2)).b;
            if (!z77Var.w4()) {
                hx5 K = hx5.K(w6bVar, view);
                K.b(2131232386, ue6.M0(2131743191, null), new Runnable() {
                    @Override
                    public final void run() {
                        byte b = r3;
                        z77 z77Var2 = z77Var;
                        w6b w6bVar2 = w6bVar;
                        switch (b) {
                            case 0:
                                w6bVar2.presentFragment(new ia7(z77Var2));
                                return;
                            default:
                                Bundle bundle = new Bundle();
                                bundle.putLong("chat_id", w6bVar2.b);
                                bundle.putInt("message_id", z77Var2.e1());
                                bundle.putBoolean("need_remove_previous_same_chat_activity", false);
                                w6bVar2.presentFragment(new ov1(bundle), false);
                                return;
                        }
                    }
                }, false);
                K.b(2131232263, ue6.M0(2131743192, null), new Runnable() {
                    @Override
                    public final void run() {
                        byte b = r3;
                        z77 z77Var2 = z77Var;
                        w6b w6bVar2 = w6bVar;
                        switch (b) {
                            case 0:
                                w6bVar2.presentFragment(new ia7(z77Var2));
                                return;
                            default:
                                Bundle bundle = new Bundle();
                                bundle.putLong("chat_id", w6bVar2.b);
                                bundle.putInt("message_id", z77Var2.e1());
                                bundle.putBoolean("need_remove_previous_same_chat_activity", false);
                                w6bVar2.presentFragment(new ov1(bundle), false);
                                return;
                        }
                    }
                }, false);
                K.Z(w6bVar.T.Z0(view, false));
                K.c0();
                return true;
            }
        } else {
            int i3 = b6bVar.V;
            if (i >= i3 && i <= b6bVar.W) {
                ((p6b) w6bVar.R.get(i - i3)).c(w6bVar.a, w6bVar, hdVarArr, true);
                return true;
            }
            int i4 = b6bVar.S;
            if (i >= i4 && i <= b6bVar.T) {
                ((p6b) w6bVar.P.get(i - i4)).c(w6bVar.a, w6bVar, hdVarArr, true);
                return true;
            }
            int i5 = b6bVar.Y;
            if (i >= i5 && i <= b6bVar.Z) {
                ((p6b) w6bVar.Q.get(i - i5)).c(w6bVar.a, w6bVar, hdVarArr, true);
                return true;
            }
        }
        return false;
    }

    @Override
    public final void v(int i, float f, float f2, z94 z94Var) {
        this.a.t0();
    }

    @Override
    public final void D(float f, int i) {
    }
}
