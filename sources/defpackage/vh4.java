package defpackage;

import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class vh4 implements ud, oe9 {
    public final byte a;
    public final yi4 b;

    public vh4(yi4 yi4Var, byte b) {
        this.a = b;
        this.b = yi4Var;
    }

    @Override
    public final boolean d(int i, View view) {
        yi4 yi4Var = this.b;
        oi4 oi4Var = (oi4) yi4Var.Q.get(i);
        if (oi4Var != null && (view instanceof ajc)) {
            ajc ajcVar = (ajc) view;
            yi4Var.C0(oi4Var, ajcVar.getName(), ajcVar.getCurrentObject(), oi4Var.g);
            return true;
        }
        return false;
    }

    @Override
    public final void p(ce ceVar, int i) {
        byte b = this.a;
        yi4 yi4Var = this.b;
        switch (b) {
            case 0:
                yi4Var.x0();
                return;
            case 1:
            default:
                yi4Var.finishFragment();
                return;
            case 2:
                ce ceVar2 = null;
                if (yi4Var.getParentActivity() != null) {
                    ce ceVar3 = new ce(3, null, yi4Var.getParentActivity());
                    ceVar3.j0 = false;
                    ceVar3.show();
                    ceVar2 = ceVar3;
                }
                TLRPC.TL_messages_updateDialogFilter tL_messages_updateDialogFilter = new TLRPC.TL_messages_updateDialogFilter();
                tL_messages_updateDialogFilter.id = yi4Var.r.a;
                yi4Var.getConnectionsManager().sendRequest(tL_messages_updateDialogFilter, new xy3(yi4Var, ceVar2, (byte) 2));
                return;
            case 3:
                yi4Var.x0();
                return;
        }
    }
}
