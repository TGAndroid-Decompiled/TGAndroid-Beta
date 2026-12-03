package defpackage;

import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class dh4 implements md, bc9 {
    public final byte a;
    public final gi4 b;

    public dh4(gi4 gi4Var, byte b) {
        this.a = b;
        this.b = gi4Var;
    }

    @Override
    public final boolean c(int i, View view) {
        gi4 gi4Var = this.b;
        wh4 wh4Var = (wh4) gi4Var.Q.get(i);
        if (wh4Var != null && (view instanceof ugc)) {
            ugc ugcVar = (ugc) view;
            gi4Var.B0(wh4Var, ugcVar.getName(), ugcVar.getCurrentObject(), wh4Var.g);
            return true;
        }
        return false;
    }

    @Override
    public final void n(pd pdVar, int i) {
        byte b = this.a;
        gi4 gi4Var = this.b;
        switch (b) {
            case 0:
                gi4Var.w0();
                return;
            case 1:
            default:
                gi4Var.finishFragment();
                return;
            case 2:
                pd pdVar2 = null;
                if (gi4Var.getParentActivity() != null) {
                    pd pdVar3 = new pd(3, null, gi4Var.getParentActivity());
                    pdVar3.j0 = false;
                    pdVar3.show();
                    pdVar2 = pdVar3;
                }
                TLRPC.TL_messages_updateDialogFilter tL_messages_updateDialogFilter = new TLRPC.TL_messages_updateDialogFilter();
                tL_messages_updateDialogFilter.id = gi4Var.r.a;
                gi4Var.getConnectionsManager().sendRequest(tL_messages_updateDialogFilter, new py3(gi4Var, pdVar2, (byte) 2));
                return;
            case 3:
                gi4Var.w0();
                return;
        }
    }
}
