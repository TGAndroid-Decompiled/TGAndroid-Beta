package defpackage;

import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class hf4 implements ed, b99 {
    public final byte a;
    public final kg4 b;

    public hf4(kg4 kg4Var, byte b) {
        this.a = b;
        this.b = kg4Var;
    }

    @Override
    public final boolean e(int i, View view) {
        kg4 kg4Var = this.b;
        bg4 bg4Var = (bg4) kg4Var.Q.get(i);
        if (bg4Var != null && (view instanceof mdc)) {
            mdc mdcVar = (mdc) view;
            kg4Var.A0(bg4Var, mdcVar.getName(), mdcVar.getCurrentObject(), bg4Var.g);
            return true;
        }
        return false;
    }

    @Override
    public final void w(hd hdVar, int i) {
        byte b = this.a;
        kg4 kg4Var = this.b;
        switch (b) {
            case 0:
                kg4Var.u0();
                return;
            case 1:
            default:
                kg4Var.finishFragment();
                return;
            case 2:
                hd hdVar2 = null;
                if (kg4Var.getParentActivity() != null) {
                    hd hdVar3 = new hd(3, null, kg4Var.getParentActivity());
                    hdVar3.j0 = false;
                    hdVar3.show();
                    hdVar2 = hdVar3;
                }
                TLRPC.TL_messages_updateDialogFilter tL_messages_updateDialogFilter = new TLRPC.TL_messages_updateDialogFilter();
                tL_messages_updateDialogFilter.id = kg4Var.r.a;
                kg4Var.getConnectionsManager().sendRequest(tL_messages_updateDialogFilter, new vw3(kg4Var, hdVar2, (byte) 2));
                return;
            case 3:
                kg4Var.u0();
                return;
        }
    }
}
