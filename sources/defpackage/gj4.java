package defpackage;

import android.view.View;
import org.telegram.tgnet.TLMethod;
public final class gj4 implements re, sg9 {
    public final byte a;
    public final ik4 b;

    public gj4(ik4 ik4Var, byte b) {
        this.a = b;
        this.b = ik4Var;
    }

    @Override
    public final boolean f(int i, View view) {
        ik4 ik4Var = this.b;
        ak4 ak4Var = (ak4) ik4Var.T.get(i);
        if (ak4Var != null && (view instanceof q9f)) {
            q9f q9fVar = (q9f) view;
            ik4Var.J0(ak4Var, q9fVar.getName(), q9fVar.getCurrentObject(), ak4Var.g);
            return true;
        }
        return false;
    }

    @Override
    public final void u(ze zeVar, int i) {
        byte b = this.a;
        ik4 ik4Var = this.b;
        switch (b) {
            case 0:
                ik4Var.E0();
                return;
            case 1:
            default:
                ik4Var.finishFragment();
                return;
            case 2:
                ze zeVar2 = null;
                if (ik4Var.getParentActivity() != null) {
                    ze zeVar3 = new ze(3, null, ik4Var.getParentActivity());
                    zeVar3.m0 = false;
                    zeVar3.show();
                    zeVar2 = zeVar3;
                }
                ?? tLMethod = new TLMethod();
                tLMethod.id = ik4Var.r.a;
                ik4Var.getConnectionsManager().sendRequest(tLMethod, new j04(ik4Var, zeVar2, (byte) 3));
                return;
            case 3:
                ik4Var.E0();
                return;
        }
    }
}
