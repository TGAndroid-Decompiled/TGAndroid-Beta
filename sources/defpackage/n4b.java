package defpackage;

import android.os.Bundle;
import android.view.View;
public final class n4b implements ha9, d94 {
    public final q5b a;

    public n4b(q5b q5bVar) {
        this.a = q5bVar;
    }

    @Override
    public final void B(int i, float f, float f2, e94 e94Var) {
        this.a.s0();
    }

    @Override
    public final boolean d(int i, View view) {
        final q5b q5bVar = this.a;
        id[] idVarArr = q5bVar.h0;
        v4b v4bVar = q5bVar.X;
        int i2 = v4bVar.J;
        if (i >= i2 && i <= v4bVar.K) {
            final a77 a77Var = ((n5b) q5bVar.z0.get(i - i2)).b;
            if (!a77Var.w4()) {
                jw5 K = jw5.K(q5bVar, view);
                K.b(2131232386, xd6.M0(2131743193, null), new Runnable() {
                    @Override
                    public final void run() {
                        byte b = r3;
                        a77 a77Var2 = a77Var;
                        q5b q5bVar2 = q5bVar;
                        switch (b) {
                            case 0:
                                q5bVar2.presentFragment(new i97(a77Var2));
                                return;
                            default:
                                Bundle bundle = new Bundle();
                                bundle.putLong("chat_id", q5bVar2.b);
                                bundle.putInt("message_id", a77Var2.e1());
                                bundle.putBoolean("need_remove_previous_same_chat_activity", false);
                                q5bVar2.presentFragment(new cv1(bundle), false);
                                return;
                        }
                    }
                }, false);
                K.b(2131232263, xd6.M0(2131743194, null), new Runnable() {
                    @Override
                    public final void run() {
                        byte b = r3;
                        a77 a77Var2 = a77Var;
                        q5b q5bVar2 = q5bVar;
                        switch (b) {
                            case 0:
                                q5bVar2.presentFragment(new i97(a77Var2));
                                return;
                            default:
                                Bundle bundle = new Bundle();
                                bundle.putLong("chat_id", q5bVar2.b);
                                bundle.putInt("message_id", a77Var2.e1());
                                bundle.putBoolean("need_remove_previous_same_chat_activity", false);
                                q5bVar2.presentFragment(new cv1(bundle), false);
                                return;
                        }
                    }
                }, false);
                K.Z(q5bVar.T.Y0(view, false));
                K.c0();
                return true;
            }
        } else {
            int i3 = v4bVar.V;
            if (i >= i3 && i <= v4bVar.W) {
                ((j5b) q5bVar.R.get(i - i3)).c(q5bVar.a, q5bVar, idVarArr, true);
                return true;
            }
            int i4 = v4bVar.S;
            if (i >= i4 && i <= v4bVar.T) {
                ((j5b) q5bVar.P.get(i - i4)).c(q5bVar.a, q5bVar, idVarArr, true);
                return true;
            }
            int i5 = v4bVar.Y;
            if (i >= i5 && i <= v4bVar.Z) {
                ((j5b) q5bVar.Q.get(i - i5)).c(q5bVar.a, q5bVar, idVarArr, true);
                return true;
            }
        }
        return false;
    }

    @Override
    public final void X(float f, int i) {
    }
}
