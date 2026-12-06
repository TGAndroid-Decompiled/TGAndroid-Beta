package defpackage;

import android.os.Bundle;
import android.view.View;
public final class i8b implements sd9, wa4 {
    public final l9b a;

    public i8b(l9b l9bVar) {
        this.a = l9bVar;
    }

    @Override
    public final boolean d(int i, View view) {
        final l9b l9bVar = this.a;
        wd[] wdVarArr = l9bVar.h0;
        q8b q8bVar = l9bVar.X;
        int i2 = q8bVar.J;
        if (i >= i2 && i <= q8bVar.K) {
            final k97 k97Var = ((i9b) l9bVar.z0.get(i - i2)).b;
            if (!k97Var.x4()) {
                sy5 K = sy5.K(l9bVar, view);
                K.b(2131232386, fg6.M0(2131743143, null), new Runnable() {
                    @Override
                    public final void run() {
                        byte b = r3;
                        k97 k97Var2 = k97Var;
                        l9b l9bVar2 = l9bVar;
                        switch (b) {
                            case 0:
                                l9bVar2.presentFragment(new tb7(k97Var2));
                                return;
                            default:
                                Bundle bundle = new Bundle();
                                bundle.putLong("chat_id", l9bVar2.b);
                                bundle.putInt("message_id", k97Var2.f1());
                                bundle.putBoolean("need_remove_previous_same_chat_activity", false);
                                l9bVar2.presentFragment(new gw1(bundle), false);
                                return;
                        }
                    }
                }, false);
                K.b(2131232263, fg6.M0(2131743144, null), new Runnable() {
                    @Override
                    public final void run() {
                        byte b = r3;
                        k97 k97Var2 = k97Var;
                        l9b l9bVar2 = l9bVar;
                        switch (b) {
                            case 0:
                                l9bVar2.presentFragment(new tb7(k97Var2));
                                return;
                            default:
                                Bundle bundle = new Bundle();
                                bundle.putLong("chat_id", l9bVar2.b);
                                bundle.putInt("message_id", k97Var2.f1());
                                bundle.putBoolean("need_remove_previous_same_chat_activity", false);
                                l9bVar2.presentFragment(new gw1(bundle), false);
                                return;
                        }
                    }
                }, false);
                K.Z(l9bVar.T.a1(view, false));
                K.c0();
                return true;
            }
        } else {
            int i3 = q8bVar.V;
            if (i >= i3 && i <= q8bVar.W) {
                ((e9b) l9bVar.R.get(i - i3)).c(l9bVar.a, l9bVar, wdVarArr, true);
                return true;
            }
            int i4 = q8bVar.S;
            if (i >= i4 && i <= q8bVar.T) {
                ((e9b) l9bVar.P.get(i - i4)).c(l9bVar.a, l9bVar, wdVarArr, true);
                return true;
            }
            int i5 = q8bVar.Y;
            if (i >= i5 && i <= q8bVar.Z) {
                ((e9b) l9bVar.Q.get(i - i5)).c(l9bVar.a, l9bVar, wdVarArr, true);
                return true;
            }
        }
        return false;
    }

    @Override
    public final void q(int i, float f, float f2, xa4 xa4Var) {
        this.a.t0();
    }

    @Override
    public final void J(float f, int i) {
    }
}
