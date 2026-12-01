package defpackage;

import android.os.Bundle;
import android.view.View;
public final class r5b implements jb9, z94 {
    public final v6b a;

    public r5b(v6b v6bVar) {
        this.a = v6bVar;
    }

    @Override
    public final boolean c(int i, View view) {
        final v6b v6bVar = this.a;
        hd[] hdVarArr = v6bVar.h0;
        a6b a6bVar = v6bVar.X;
        int i2 = a6bVar.J;
        if (i >= i2 && i <= a6bVar.K) {
            final a87 a87Var = ((s6b) v6bVar.z0.get(i - i2)).b;
            if (!a87Var.w4()) {
                ix5 K = ix5.K(v6bVar, view);
                K.b(2131232386, ve6.M0(2131743193, null), new Runnable() {
                    @Override
                    public final void run() {
                        byte b = r3;
                        a87 a87Var2 = a87Var;
                        v6b v6bVar2 = v6bVar;
                        switch (b) {
                            case 0:
                                v6bVar2.presentFragment(new ja7(a87Var2));
                                return;
                            default:
                                Bundle bundle = new Bundle();
                                bundle.putLong("chat_id", v6bVar2.b);
                                bundle.putInt("message_id", a87Var2.e1());
                                bundle.putBoolean("need_remove_previous_same_chat_activity", false);
                                v6bVar2.presentFragment(new ov1(bundle), false);
                                return;
                        }
                    }
                }, false);
                K.b(2131232263, ve6.M0(2131743194, null), new Runnable() {
                    @Override
                    public final void run() {
                        byte b = r3;
                        a87 a87Var2 = a87Var;
                        v6b v6bVar2 = v6bVar;
                        switch (b) {
                            case 0:
                                v6bVar2.presentFragment(new ja7(a87Var2));
                                return;
                            default:
                                Bundle bundle = new Bundle();
                                bundle.putLong("chat_id", v6bVar2.b);
                                bundle.putInt("message_id", a87Var2.e1());
                                bundle.putBoolean("need_remove_previous_same_chat_activity", false);
                                v6bVar2.presentFragment(new ov1(bundle), false);
                                return;
                        }
                    }
                }, false);
                K.Z(v6bVar.T.Z0(view, false));
                K.c0();
                return true;
            }
        } else {
            int i3 = a6bVar.V;
            if (i >= i3 && i <= a6bVar.W) {
                ((o6b) v6bVar.R.get(i - i3)).c(v6bVar.a, v6bVar, hdVarArr, true);
                return true;
            }
            int i4 = a6bVar.S;
            if (i >= i4 && i <= a6bVar.T) {
                ((o6b) v6bVar.P.get(i - i4)).c(v6bVar.a, v6bVar, hdVarArr, true);
                return true;
            }
            int i5 = a6bVar.Y;
            if (i >= i5 && i <= a6bVar.Z) {
                ((o6b) v6bVar.Q.get(i - i5)).c(v6bVar.a, v6bVar, hdVarArr, true);
                return true;
            }
        }
        return false;
    }

    @Override
    public final void v(int i, float f, float f2, aa4 aa4Var) {
        this.a.s0();
    }

    @Override
    public final void D(float f, int i) {
    }
}
