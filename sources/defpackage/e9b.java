package defpackage;

import android.os.Bundle;
import android.view.View;
public final class e9b implements xe9, ab4 {
    public final hab a;

    public e9b(hab habVar) {
        this.a = habVar;
    }

    @Override
    public final boolean d(int i, View view) {
        final hab habVar = this.a;
        de[] deVarArr = habVar.h0;
        m9b m9bVar = habVar.X;
        int i2 = m9bVar.J;
        if (i >= i2 && i <= m9bVar.K) {
            final pa7 pa7Var = ((eab) habVar.z0.get(i - i2)).b;
            if (!pa7Var.x4()) {
                wz5 K = wz5.K(habVar, view);
                K.b(2131232388, kh6.M0(2131743134, null), new Runnable() {
                    @Override
                    public final void run() {
                        byte b = r3;
                        pa7 pa7Var2 = pa7Var;
                        hab habVar2 = habVar;
                        switch (b) {
                            case 0:
                                habVar2.presentFragment(new zc7(pa7Var2));
                                return;
                            default:
                                Bundle bundle = new Bundle();
                                bundle.putLong("chat_id", habVar2.b);
                                bundle.putInt("message_id", pa7Var2.f1());
                                bundle.putBoolean("need_remove_previous_same_chat_activity", false);
                                habVar2.presentFragment(new kw1(bundle), false);
                                return;
                        }
                    }
                }, false);
                K.b(2131232265, kh6.M0(2131743135, null), new Runnable() {
                    @Override
                    public final void run() {
                        byte b = r3;
                        pa7 pa7Var2 = pa7Var;
                        hab habVar2 = habVar;
                        switch (b) {
                            case 0:
                                habVar2.presentFragment(new zc7(pa7Var2));
                                return;
                            default:
                                Bundle bundle = new Bundle();
                                bundle.putLong("chat_id", habVar2.b);
                                bundle.putInt("message_id", pa7Var2.f1());
                                bundle.putBoolean("need_remove_previous_same_chat_activity", false);
                                habVar2.presentFragment(new kw1(bundle), false);
                                return;
                        }
                    }
                }, false);
                K.Z(habVar.T.a1(view, false));
                K.c0();
                return true;
            }
        } else {
            int i3 = m9bVar.V;
            if (i >= i3 && i <= m9bVar.W) {
                ((aab) habVar.R.get(i - i3)).c(habVar.a, habVar, deVarArr, true);
                return true;
            }
            int i4 = m9bVar.S;
            if (i >= i4 && i <= m9bVar.T) {
                ((aab) habVar.P.get(i - i4)).c(habVar.a, habVar, deVarArr, true);
                return true;
            }
            int i5 = m9bVar.Y;
            if (i >= i5 && i <= m9bVar.Z) {
                ((aab) habVar.Q.get(i - i5)).c(habVar.a, habVar, deVarArr, true);
                return true;
            }
        }
        return false;
    }

    @Override
    public final void t(int i, float f, float f2, bb4 bb4Var) {
        this.a.t0();
    }

    @Override
    public final void D(float f, int i) {
    }
}
