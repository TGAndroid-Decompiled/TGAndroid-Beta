package defpackage;

import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class of4 implements fe, k99 {
    public final byte a;
    public final rg4 b;

    public of4(rg4 rg4Var, byte b) {
        this.a = b;
        this.b = rg4Var;
    }

    @Override
    public final boolean d(int i, View view) {
        rg4 rg4Var = this.b;
        ig4 ig4Var = (ig4) rg4Var.Q.get(i);
        if (ig4Var != null && (view instanceof xdc)) {
            xdc xdcVar = (xdc) view;
            rg4Var.B0(ig4Var, xdcVar.getName(), xdcVar.getCurrentObject(), ig4Var.g);
            return true;
        }
        return false;
    }

    @Override
    public final void v(ie ieVar, int i) {
        byte b = this.a;
        rg4 rg4Var = this.b;
        switch (b) {
            case 0:
                rg4Var.w0();
                return;
            case 1:
            default:
                rg4Var.finishFragment();
                return;
            case 2:
                ie ieVar2 = null;
                if (rg4Var.getParentActivity() != null) {
                    ie ieVar3 = new ie(3, null, rg4Var.getParentActivity());
                    ieVar3.j0 = false;
                    ieVar3.show();
                    ieVar2 = ieVar3;
                }
                TLRPC.TL_messages_updateDialogFilter tL_messages_updateDialogFilter = new TLRPC.TL_messages_updateDialogFilter();
                tL_messages_updateDialogFilter.id = rg4Var.r.a;
                rg4Var.getConnectionsManager().sendRequest(tL_messages_updateDialogFilter, new sx3(rg4Var, ieVar2, (byte) 2));
                return;
            case 3:
                rg4Var.w0();
                return;
        }
    }
}
