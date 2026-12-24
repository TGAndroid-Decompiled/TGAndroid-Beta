package defpackage;

import android.os.Bundle;
import android.view.View;
public final class jkb implements ko9, hg4 {
    public final llb a;

    public jkb(llb llbVar) {
        this.a = llbVar;
    }

    @Override
    public final boolean d(int i, View view) {
        final llb llbVar = this.a;
        ef[] efVarArr = llbVar.k0;
        rkb rkbVar = llbVar.a0;
        int i2 = rkbVar.M;
        if (i >= i2 && i <= rkbVar.N) {
            final fi7 fi7Var = ((jlb) llbVar.C0.get(i - i2)).b;
            if (!fi7Var.I4()) {
                g76 K = g76.K(llbVar, view);
                K.b(2131232393, xo6.M0(2131742992, null), new Runnable() {
                    @Override
                    public final void run() {
                        byte b = r3;
                        fi7 fi7Var2 = fi7Var;
                        llb llbVar2 = llbVar;
                        switch (b) {
                            case 0:
                                llbVar2.presentFragment(new qk7(fi7Var2));
                                return;
                            default:
                                Bundle bundle = new Bundle();
                                bundle.putLong("chat_id", llbVar2.b);
                                bundle.putInt("message_id", fi7Var2.i1());
                                bundle.putBoolean("need_remove_previous_same_chat_activity", false);
                                llbVar2.presentFragment(new yx1(bundle), false);
                                return;
                        }
                    }
                }, false);
                K.b(2131232270, xo6.M0(2131742993, null), new Runnable() {
                    @Override
                    public final void run() {
                        byte b = r3;
                        fi7 fi7Var2 = fi7Var;
                        llb llbVar2 = llbVar;
                        switch (b) {
                            case 0:
                                llbVar2.presentFragment(new qk7(fi7Var2));
                                return;
                            default:
                                Bundle bundle = new Bundle();
                                bundle.putLong("chat_id", llbVar2.b);
                                bundle.putInt("message_id", fi7Var2.i1());
                                bundle.putBoolean("need_remove_previous_same_chat_activity", false);
                                llbVar2.presentFragment(new yx1(bundle), false);
                                return;
                        }
                    }
                }, false);
                K.Z(llbVar.W.c1(view, false));
                K.c0();
                return true;
            }
        } else {
            int i3 = rkbVar.Y;
            if (i >= i3 && i <= rkbVar.Z) {
                ((flb) llbVar.U.get(i - i3)).c(llbVar.a, llbVar, efVarArr, true);
                return true;
            }
            int i4 = rkbVar.V;
            if (i >= i4 && i <= rkbVar.W) {
                ((flb) llbVar.S.get(i - i4)).c(llbVar.a, llbVar, efVarArr, true);
                return true;
            }
            int i5 = rkbVar.b0;
            if (i >= i5 && i <= rkbVar.c0) {
                ((flb) llbVar.T.get(i - i5)).c(llbVar.a, llbVar, efVarArr, true);
                return true;
            }
        }
        return false;
    }

    @Override
    public final void w(int i, float f, float f2, ig4 ig4Var) {
        this.a.B0();
    }

    @Override
    public final void v0(float f, int i) {
    }
}
