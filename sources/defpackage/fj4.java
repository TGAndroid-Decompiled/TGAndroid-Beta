package defpackage;

import android.view.View;
import org.telegram.tgnet.TLMethod;
public final class fj4 implements re, af9 {
    public final byte a;
    public final hk4 b;

    public fj4(hk4 hk4Var, byte b) {
        this.a = b;
        this.b = hk4Var;
    }

    @Override
    public final boolean f(int i, View view) {
        hk4 hk4Var = this.b;
        zj4 zj4Var = (zj4) hk4Var.T.get(i);
        if (zj4Var != null && (view instanceof y5f)) {
            y5f y5fVar = (y5f) view;
            hk4Var.J0(zj4Var, y5fVar.getName(), y5fVar.getCurrentObject(), zj4Var.g);
            return true;
        }
        return false;
    }

    @Override
    public final void u(ze zeVar, int i) {
        byte b = this.a;
        hk4 hk4Var = this.b;
        switch (b) {
            case 0:
                hk4Var.E0();
                return;
            case 1:
            default:
                hk4Var.finishFragment();
                return;
            case 2:
                ze zeVar2 = null;
                if (hk4Var.getParentActivity() != null) {
                    ze zeVar3 = new ze(3, null, hk4Var.getParentActivity());
                    zeVar3.m0 = false;
                    zeVar3.show();
                    zeVar2 = zeVar3;
                }
                ?? tLMethod = new TLMethod();
                tLMethod.id = hk4Var.r.a;
                hk4Var.getConnectionsManager().sendRequest(tLMethod, new i04(hk4Var, zeVar2, (byte) 3));
                return;
            case 3:
                hk4Var.E0();
                return;
        }
    }
}
