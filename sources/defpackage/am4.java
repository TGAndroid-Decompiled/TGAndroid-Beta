package defpackage;

import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class am4 implements wd, rm9 {
    public final byte a;
    public final bn4 b;

    public am4(bn4 bn4Var, byte b) {
        this.a = b;
        this.b = bn4Var;
    }

    @Override
    public final boolean d(int i, View view) {
        bn4 bn4Var = this.b;
        tm4 tm4Var = (tm4) bn4Var.T.get(i);
        if (tm4Var != null && (view instanceof wtc)) {
            wtc wtcVar = (wtc) view;
            bn4Var.J0(tm4Var, wtcVar.getName(), wtcVar.getCurrentObject(), tm4Var.g);
            return true;
        }
        return false;
    }

    @Override
    public final void p(ee eeVar, int i) {
        byte b = this.a;
        bn4 bn4Var = this.b;
        switch (b) {
            case 0:
                bn4Var.E0();
                return;
            case 1:
            default:
                bn4Var.finishFragment();
                return;
            case 2:
                ee eeVar2 = null;
                if (bn4Var.getParentActivity() != null) {
                    ee eeVar3 = new ee(3, null, bn4Var.getParentActivity());
                    eeVar3.m0 = false;
                    eeVar3.show();
                    eeVar2 = eeVar3;
                }
                TLRPC.TL_messages_updateDialogFilter tL_messages_updateDialogFilter = new TLRPC.TL_messages_updateDialogFilter();
                tL_messages_updateDialogFilter.id = bn4Var.r.a;
                bn4Var.getConnectionsManager().sendRequest(tL_messages_updateDialogFilter, new i24(bn4Var, eeVar2, (byte) 2));
                return;
            case 3:
                bn4Var.E0();
                return;
        }
    }
}
