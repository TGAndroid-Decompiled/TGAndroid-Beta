package defpackage;

import android.os.Bundle;
import android.view.View;
public final class k6b implements bc9, sa4 {
    public final o7b a;

    public k6b(o7b o7bVar) {
        this.a = o7bVar;
    }

    @Override
    public final void D(int i, float f, float f2, ta4 ta4Var) {
        this.a.t0();
    }

    @Override
    public final boolean c(int i, View view) {
        final o7b o7bVar = this.a;
        pd[] pdVarArr = o7bVar.h0;
        t6b t6bVar = o7bVar.X;
        int i2 = t6bVar.J;
        if (i >= i2 && i <= t6bVar.K) {
            final s87 s87Var = ((l7b) o7bVar.z0.get(i - i2)).b;
            if (!s87Var.w4()) {
                by5 K = by5.K(o7bVar, view);
                K.b(2131232386, of6.M0(2131743187, null), new Runnable() {
                    @Override
                    public final void run() {
                        byte b = r3;
                        s87 s87Var2 = s87Var;
                        o7b o7bVar2 = o7bVar;
                        switch (b) {
                            case 0:
                                o7bVar2.presentFragment(new bb7(s87Var2));
                                return;
                            default:
                                Bundle bundle = new Bundle();
                                bundle.putLong("chat_id", o7bVar2.b);
                                bundle.putInt("message_id", s87Var2.e1());
                                bundle.putBoolean("need_remove_previous_same_chat_activity", false);
                                o7bVar2.presentFragment(new bw1(bundle), false);
                                return;
                        }
                    }
                }, false);
                K.b(2131232263, of6.M0(2131743188, null), new Runnable() {
                    @Override
                    public final void run() {
                        byte b = r3;
                        s87 s87Var2 = s87Var;
                        o7b o7bVar2 = o7bVar;
                        switch (b) {
                            case 0:
                                o7bVar2.presentFragment(new bb7(s87Var2));
                                return;
                            default:
                                Bundle bundle = new Bundle();
                                bundle.putLong("chat_id", o7bVar2.b);
                                bundle.putInt("message_id", s87Var2.e1());
                                bundle.putBoolean("need_remove_previous_same_chat_activity", false);
                                o7bVar2.presentFragment(new bw1(bundle), false);
                                return;
                        }
                    }
                }, false);
                K.Z(o7bVar.T.Z0(view, false));
                K.c0();
                return true;
            }
        } else {
            int i3 = t6bVar.V;
            if (i >= i3 && i <= t6bVar.W) {
                ((h7b) o7bVar.R.get(i - i3)).c(o7bVar.a, o7bVar, pdVarArr, true);
                return true;
            }
            int i4 = t6bVar.S;
            if (i >= i4 && i <= t6bVar.T) {
                ((h7b) o7bVar.P.get(i - i4)).c(o7bVar.a, o7bVar, pdVarArr, true);
                return true;
            }
            int i5 = t6bVar.Y;
            if (i >= i5 && i <= t6bVar.Z) {
                ((h7b) o7bVar.Q.get(i - i5)).c(o7bVar.a, o7bVar, pdVarArr, true);
                return true;
            }
        }
        return false;
    }

    @Override
    public final void G(float f, int i) {
    }
}
