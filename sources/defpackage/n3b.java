package defpackage;

import android.os.Bundle;
import android.view.View;
public final class n3b implements k99, v94 {
    public final q4b a;

    public n3b(q4b q4bVar) {
        this.a = q4bVar;
    }

    @Override
    public final void B(int i, float f, float f2, w94 w94Var) {
        this.a.t0();
    }

    @Override
    public final boolean d(int i, View view) {
        final q4b q4bVar = this.a;
        ie[] ieVarArr = q4bVar.h0;
        v3b v3bVar = q4bVar.X;
        int i2 = v3bVar.J;
        if (i >= i2 && i <= v3bVar.K) {
            final s67 s67Var = ((n4b) q4bVar.z0.get(i - i2)).b;
            if (!s67Var.w4()) {
                bw5 I = bw5.I(q4bVar, view);
                I.b(2131232384, nd6.M0(2131743169, null), new Runnable() {
                    @Override
                    public final void run() {
                        byte b = r3;
                        s67 s67Var2 = s67Var;
                        q4b q4bVar2 = q4bVar;
                        switch (b) {
                            case 0:
                                q4bVar2.presentFragment(new a97(s67Var2));
                                return;
                            default:
                                Bundle bundle = new Bundle();
                                bundle.putLong("chat_id", q4bVar2.b);
                                bundle.putInt("message_id", s67Var2.e1());
                                bundle.putBoolean("need_remove_previous_same_chat_activity", false);
                                q4bVar2.presentFragment(new zv1(bundle), false);
                                return;
                        }
                    }
                }, false);
                I.b(2131232261, nd6.M0(2131743170, null), new Runnable() {
                    @Override
                    public final void run() {
                        byte b = r3;
                        s67 s67Var2 = s67Var;
                        q4b q4bVar2 = q4bVar;
                        switch (b) {
                            case 0:
                                q4bVar2.presentFragment(new a97(s67Var2));
                                return;
                            default:
                                Bundle bundle = new Bundle();
                                bundle.putLong("chat_id", q4bVar2.b);
                                bundle.putInt("message_id", s67Var2.e1());
                                bundle.putBoolean("need_remove_previous_same_chat_activity", false);
                                q4bVar2.presentFragment(new zv1(bundle), false);
                                return;
                        }
                    }
                }, false);
                I.X(q4bVar.T.X0(view, false));
                I.a0();
                return true;
            }
        } else {
            int i3 = v3bVar.V;
            if (i >= i3 && i <= v3bVar.W) {
                ((j4b) q4bVar.R.get(i - i3)).c(q4bVar.a, q4bVar, ieVarArr, true);
                return true;
            }
            int i4 = v3bVar.S;
            if (i >= i4 && i <= v3bVar.T) {
                ((j4b) q4bVar.P.get(i - i4)).c(q4bVar.a, q4bVar, ieVarArr, true);
                return true;
            }
            int i5 = v3bVar.Y;
            if (i >= i5 && i <= v3bVar.Z) {
                ((j4b) q4bVar.Q.get(i - i5)).c(q4bVar.a, q4bVar, ieVarArr, true);
                return true;
            }
        }
        return false;
    }

    @Override
    public final void X(float f, int i) {
    }
}
