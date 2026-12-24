package defpackage;

import android.os.Bundle;
import android.view.View;
public final class lcb implements rh9, nb4 {
    public final pdb a;

    public lcb(pdb pdbVar) {
        this.a = pdbVar;
    }

    @Override
    public final boolean e(int i, View view) {
        final pdb pdbVar = this.a;
        de[] deVarArr = pdbVar.h0;
        ucb ucbVar = pdbVar.X;
        int i2 = ucbVar.J;
        if (i >= i2 && i <= ucbVar.K) {
            final fc7 fc7Var = ((mdb) pdbVar.z0.get(i - i2)).b;
            if (!fc7Var.G4()) {
                g16 K = g16.K(pdbVar, view);
                K.b(2131232392, wi6.M0(2131743023, null), new Runnable() {
                    @Override
                    public final void run() {
                        byte b = r3;
                        fc7 fc7Var2 = fc7Var;
                        pdb pdbVar2 = pdbVar;
                        switch (b) {
                            case 0:
                                pdbVar2.presentFragment(new pe7(fc7Var2));
                                return;
                            default:
                                Bundle bundle = new Bundle();
                                bundle.putLong("chat_id", pdbVar2.b);
                                bundle.putInt("message_id", fc7Var2.i1());
                                bundle.putBoolean("need_remove_previous_same_chat_activity", false);
                                pdbVar2.presentFragment(new zv1(bundle), false);
                                return;
                        }
                    }
                }, false);
                K.b(2131232269, wi6.M0(2131743024, null), new Runnable() {
                    @Override
                    public final void run() {
                        byte b = r3;
                        fc7 fc7Var2 = fc7Var;
                        pdb pdbVar2 = pdbVar;
                        switch (b) {
                            case 0:
                                pdbVar2.presentFragment(new pe7(fc7Var2));
                                return;
                            default:
                                Bundle bundle = new Bundle();
                                bundle.putLong("chat_id", pdbVar2.b);
                                bundle.putInt("message_id", fc7Var2.i1());
                                bundle.putBoolean("need_remove_previous_same_chat_activity", false);
                                pdbVar2.presentFragment(new zv1(bundle), false);
                                return;
                        }
                    }
                }, false);
                K.Z(pdbVar.T.c1(view, false));
                K.c0();
                return true;
            }
        } else {
            int i3 = ucbVar.V;
            if (i >= i3 && i <= ucbVar.W) {
                ((idb) pdbVar.R.get(i - i3)).c(pdbVar.a, pdbVar, deVarArr, true);
                return true;
            }
            int i4 = ucbVar.S;
            if (i >= i4 && i <= ucbVar.T) {
                ((idb) pdbVar.P.get(i - i4)).c(pdbVar.a, pdbVar, deVarArr, true);
                return true;
            }
            int i5 = ucbVar.Y;
            if (i >= i5 && i <= ucbVar.Z) {
                ((idb) pdbVar.Q.get(i - i5)).c(pdbVar.a, pdbVar, deVarArr, true);
                return true;
            }
        }
        return false;
    }

    @Override
    public final void y(int i, float f, float f2, ob4 ob4Var) {
        this.a.u0();
    }

    @Override
    public final void o0(float f, int i) {
    }
}
