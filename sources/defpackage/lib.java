package defpackage;

import android.os.Bundle;
import android.view.View;
public final class lib implements rm9, df4 {
    public final njb a;

    public lib(njb njbVar) {
        this.a = njbVar;
    }

    @Override
    public final void L(int i, float f, float f2, ef4 ef4Var) {
        this.a.B0();
    }

    @Override
    public final boolean d(int i, View view) {
        final njb njbVar = this.a;
        ee[] eeVarArr = njbVar.k0;
        tib tibVar = njbVar.a0;
        int i2 = tibVar.M;
        if (i >= i2 && i <= tibVar.N) {
            final ug7 ug7Var = ((ljb) njbVar.C0.get(i - i2)).b;
            if (!ug7Var.B4()) {
                y56 K = y56.K(njbVar, view);
                K.b(2131232392, on6.M0(2131743068, null), new Runnable() {
                    @Override
                    public final void run() {
                        byte b = r3;
                        ug7 ug7Var2 = ug7Var;
                        njb njbVar2 = njbVar;
                        switch (b) {
                            case 0:
                                njbVar2.presentFragment(new ej7(ug7Var2));
                                return;
                            default:
                                Bundle bundle = new Bundle();
                                bundle.putLong("chat_id", njbVar2.b);
                                bundle.putInt("message_id", ug7Var2.f1());
                                bundle.putBoolean("need_remove_previous_same_chat_activity", false);
                                njbVar2.presentFragment(new zw1(bundle), false);
                                return;
                        }
                    }
                }, false);
                K.b(2131232269, on6.M0(2131743069, null), new Runnable() {
                    @Override
                    public final void run() {
                        byte b = r3;
                        ug7 ug7Var2 = ug7Var;
                        njb njbVar2 = njbVar;
                        switch (b) {
                            case 0:
                                njbVar2.presentFragment(new ej7(ug7Var2));
                                return;
                            default:
                                Bundle bundle = new Bundle();
                                bundle.putLong("chat_id", njbVar2.b);
                                bundle.putInt("message_id", ug7Var2.f1());
                                bundle.putBoolean("need_remove_previous_same_chat_activity", false);
                                njbVar2.presentFragment(new zw1(bundle), false);
                                return;
                        }
                    }
                }, false);
                K.Z(njbVar.W.b1(view, false));
                K.c0();
                return true;
            }
        } else {
            int i3 = tibVar.Y;
            if (i >= i3 && i <= tibVar.Z) {
                ((hjb) njbVar.U.get(i - i3)).c(njbVar.a, njbVar, eeVarArr, true);
                return true;
            }
            int i4 = tibVar.V;
            if (i >= i4 && i <= tibVar.W) {
                ((hjb) njbVar.S.get(i - i4)).c(njbVar.a, njbVar, eeVarArr, true);
                return true;
            }
            int i5 = tibVar.b0;
            if (i >= i5 && i <= tibVar.c0) {
                ((hjb) njbVar.T.get(i - i5)).c(njbVar.a, njbVar, eeVarArr, true);
                return true;
            }
        }
        return false;
    }

    @Override
    public final void z0(float f, int i) {
    }
}
