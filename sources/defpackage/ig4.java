package defpackage;

import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class ig4 implements ed, kb9 {
    public final byte a;
    public final lh4 b;

    public ig4(lh4 lh4Var, byte b) {
        this.a = b;
        this.b = lh4Var;
    }

    @Override
    public final boolean c(int i, View view) {
        lh4 lh4Var = this.b;
        bh4 bh4Var = (bh4) lh4Var.Q.get(i);
        if (bh4Var != null && (view instanceof agc)) {
            agc agcVar = (agc) view;
            lh4Var.B0(bh4Var, agcVar.getName(), agcVar.getCurrentObject(), bh4Var.g);
            return true;
        }
        return false;
    }

    @Override
    public final void r(hd hdVar, int i) {
        byte b = this.a;
        lh4 lh4Var = this.b;
        switch (b) {
            case 0:
                lh4Var.w0();
                return;
            case 1:
            default:
                lh4Var.finishFragment();
                return;
            case 2:
                hd hdVar2 = null;
                if (lh4Var.getParentActivity() != null) {
                    hd hdVar3 = new hd(3, null, lh4Var.getParentActivity());
                    hdVar3.j0 = false;
                    hdVar3.show();
                    hdVar2 = hdVar3;
                }
                TLRPC.TL_messages_updateDialogFilter tL_messages_updateDialogFilter = new TLRPC.TL_messages_updateDialogFilter();
                tL_messages_updateDialogFilter.id = lh4Var.r.a;
                lh4Var.getConnectionsManager().sendRequest(tL_messages_updateDialogFilter, new vx3(lh4Var, hdVar2, (byte) 2));
                return;
            case 3:
                lh4Var.w0();
                return;
        }
    }
}
