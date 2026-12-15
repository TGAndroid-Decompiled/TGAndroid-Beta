package defpackage;

import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class li4 implements vd, uf9 {
    public final byte a;
    public final nj4 b;

    public li4(nj4 nj4Var, byte b) {
        this.a = b;
        this.b = nj4Var;
    }

    @Override
    public final boolean c(int i, View view) {
        nj4 nj4Var = this.b;
        ej4 ej4Var = (ej4) nj4Var.Q.get(i);
        if (ej4Var != null && (view instanceof clc)) {
            clc clcVar = (clc) view;
            nj4Var.C0(ej4Var, clcVar.getName(), clcVar.getCurrentObject(), ej4Var.g);
            return true;
        }
        return false;
    }

    @Override
    public final void o(de deVar, int i) {
        byte b = this.a;
        nj4 nj4Var = this.b;
        switch (b) {
            case 0:
                nj4Var.x0();
                return;
            case 1:
            default:
                nj4Var.finishFragment();
                return;
            case 2:
                de deVar2 = null;
                if (nj4Var.getParentActivity() != null) {
                    de deVar3 = new de(3, null, nj4Var.getParentActivity());
                    deVar3.j0 = false;
                    deVar3.show();
                    deVar2 = deVar3;
                }
                TLRPC.TL_messages_updateDialogFilter tL_messages_updateDialogFilter = new TLRPC.TL_messages_updateDialogFilter();
                tL_messages_updateDialogFilter.id = nj4Var.r.a;
                nj4Var.getConnectionsManager().sendRequest(tL_messages_updateDialogFilter, new oz3(nj4Var, deVar2, (byte) 2));
                return;
            case 3:
                nj4Var.x0();
                return;
        }
    }
}
