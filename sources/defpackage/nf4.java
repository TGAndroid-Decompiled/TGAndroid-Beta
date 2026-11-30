package defpackage;

import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class nf4 implements fd, ha9 {
    public final byte a;
    public final qg4 b;

    public nf4(qg4 qg4Var, byte b) {
        this.a = b;
        this.b = qg4Var;
    }

    @Override
    public final boolean d(int i, View view) {
        qg4 qg4Var = this.b;
        hg4 hg4Var = (hg4) qg4Var.Q.get(i);
        if (hg4Var != null && (view instanceof tec)) {
            tec tecVar = (tec) view;
            qg4Var.A0(hg4Var, tecVar.getName(), tecVar.getCurrentObject(), hg4Var.g);
            return true;
        }
        return false;
    }

    @Override
    public final void u(id idVar, int i) {
        byte b = this.a;
        qg4 qg4Var = this.b;
        switch (b) {
            case 0:
                qg4Var.v0();
                return;
            case 1:
            default:
                qg4Var.finishFragment();
                return;
            case 2:
                id idVar2 = null;
                if (qg4Var.getParentActivity() != null) {
                    id idVar3 = new id(3, null, qg4Var.getParentActivity());
                    idVar3.j0 = false;
                    idVar3.show();
                    idVar2 = idVar3;
                }
                TLRPC.TL_messages_updateDialogFilter tL_messages_updateDialogFilter = new TLRPC.TL_messages_updateDialogFilter();
                tL_messages_updateDialogFilter.id = qg4Var.r.a;
                qg4Var.getConnectionsManager().sendRequest(tL_messages_updateDialogFilter, new yw3(qg4Var, idVar2, (byte) 2));
                return;
            case 3:
                qg4Var.v0();
                return;
        }
    }
}
