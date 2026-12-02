package defpackage;

import android.os.Bundle;
import android.view.View;
public final class l6b implements cc9, ta4 {
    public final p7b a;

    public l6b(p7b p7bVar) {
        this.a = p7bVar;
    }

    @Override
    public final void D(int i, float f, float f2, ua4 ua4Var) {
        this.a.t0();
    }

    @Override
    public final boolean c(int i, View view) {
        final p7b p7bVar = this.a;
        pd[] pdVarArr = p7bVar.h0;
        u6b u6bVar = p7bVar.X;
        int i2 = u6bVar.J;
        if (i >= i2 && i <= u6bVar.K) {
            final t87 t87Var = ((m7b) p7bVar.z0.get(i - i2)).b;
            if (!t87Var.w4()) {
                cy5 K = cy5.K(p7bVar, view);
                K.b(2131232386, pf6.M0(2131743187, null), new Runnable() {
                    @Override
                    public final void run() {
                        byte b = r3;
                        t87 t87Var2 = t87Var;
                        p7b p7bVar2 = p7bVar;
                        switch (b) {
                            case 0:
                                p7bVar2.presentFragment(new cb7(t87Var2));
                                return;
                            default:
                                Bundle bundle = new Bundle();
                                bundle.putLong("chat_id", p7bVar2.b);
                                bundle.putInt("message_id", t87Var2.e1());
                                bundle.putBoolean("need_remove_previous_same_chat_activity", false);
                                p7bVar2.presentFragment(new bw1(bundle), false);
                                return;
                        }
                    }
                }, false);
                K.b(2131232263, pf6.M0(2131743188, null), new Runnable() {
                    @Override
                    public final void run() {
                        byte b = r3;
                        t87 t87Var2 = t87Var;
                        p7b p7bVar2 = p7bVar;
                        switch (b) {
                            case 0:
                                p7bVar2.presentFragment(new cb7(t87Var2));
                                return;
                            default:
                                Bundle bundle = new Bundle();
                                bundle.putLong("chat_id", p7bVar2.b);
                                bundle.putInt("message_id", t87Var2.e1());
                                bundle.putBoolean("need_remove_previous_same_chat_activity", false);
                                p7bVar2.presentFragment(new bw1(bundle), false);
                                return;
                        }
                    }
                }, false);
                K.Z(p7bVar.T.Z0(view, false));
                K.c0();
                return true;
            }
        } else {
            int i3 = u6bVar.V;
            if (i >= i3 && i <= u6bVar.W) {
                ((i7b) p7bVar.R.get(i - i3)).c(p7bVar.a, p7bVar, pdVarArr, true);
                return true;
            }
            int i4 = u6bVar.S;
            if (i >= i4 && i <= u6bVar.T) {
                ((i7b) p7bVar.P.get(i - i4)).c(p7bVar.a, p7bVar, pdVarArr, true);
                return true;
            }
            int i5 = u6bVar.Y;
            if (i >= i5 && i <= u6bVar.Z) {
                ((i7b) p7bVar.Q.get(i - i5)).c(p7bVar.a, p7bVar, pdVarArr, true);
                return true;
            }
        }
        return false;
    }

    @Override
    public final void G(float f, int i) {
    }
}
