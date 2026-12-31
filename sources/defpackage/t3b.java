package defpackage;

import android.os.Bundle;
import android.view.View;
public final class t3b implements hb9, ka4 {
    public final t4b a;

    public t3b(t4b t4bVar) {
        this.a = t4bVar;
    }

    @Override
    public final void Q(int i, float f, float f2, la4 la4Var) {
        this.a.A0();
    }

    @Override
    public final boolean f(int i, View view) {
        final t4b t4bVar = this.a;
        bf[] bfVarArr = t4bVar.k0;
        a4b a4bVar = t4bVar.a0;
        int i2 = a4bVar.M;
        if (i >= i2 && i <= a4bVar.N) {
            final z77 z77Var = ((r4b) t4bVar.C0.get(i - i2)).b;
            if (!z77Var.K4()) {
                wx5 K = wx5.K(t4bVar, view);
                K.b(2131232393, rf6.M0(2131742958, null), new Runnable() {
                    @Override
                    public final void run() {
                        byte b = r3;
                        z77 z77Var2 = z77Var;
                        t4b t4bVar2 = t4bVar;
                        switch (b) {
                            case 0:
                                t4bVar2.presentFragment(new da7(z77Var2));
                                return;
                            default:
                                Bundle bundle = new Bundle();
                                bundle.putLong("chat_id", t4bVar2.b);
                                bundle.putInt("message_id", z77Var2.j1());
                                bundle.putBoolean("need_remove_previous_same_chat_activity", false);
                                t4bVar2.presentFragment(new wu1(bundle), false);
                                return;
                        }
                    }
                }, false);
                K.b(2131232270, rf6.M0(2131742959, null), new Runnable() {
                    @Override
                    public final void run() {
                        byte b = r3;
                        z77 z77Var2 = z77Var;
                        t4b t4bVar2 = t4bVar;
                        switch (b) {
                            case 0:
                                t4bVar2.presentFragment(new da7(z77Var2));
                                return;
                            default:
                                Bundle bundle = new Bundle();
                                bundle.putLong("chat_id", t4bVar2.b);
                                bundle.putInt("message_id", z77Var2.j1());
                                bundle.putBoolean("need_remove_previous_same_chat_activity", false);
                                t4bVar2.presentFragment(new wu1(bundle), false);
                                return;
                        }
                    }
                }, false);
                K.Z(t4bVar.W.c1(view, false));
                K.c0();
                return true;
            }
        } else {
            int i3 = a4bVar.Y;
            if (i >= i3 && i <= a4bVar.Z) {
                ((n4b) t4bVar.U.get(i - i3)).c(t4bVar.a, t4bVar, bfVarArr, true);
                return true;
            }
            int i4 = a4bVar.V;
            if (i >= i4 && i <= a4bVar.W) {
                ((n4b) t4bVar.S.get(i - i4)).c(t4bVar.a, t4bVar, bfVarArr, true);
                return true;
            }
            int i5 = a4bVar.b0;
            if (i >= i5 && i <= a4bVar.c0) {
                ((n4b) t4bVar.T.get(i - i5)).c(t4bVar.a, t4bVar, bfVarArr, true);
                return true;
            }
        }
        return false;
    }

    @Override
    public final void G0(float f, int i) {
    }
}
