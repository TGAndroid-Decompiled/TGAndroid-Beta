package defpackage;

import android.view.View;
import org.telegram.tlgen.TLMethod_messages_updateDialogFilter;
public final class en4 implements we, ko9 {
    public final byte a;
    public final go4 b;

    public en4(go4 go4Var, byte b) {
        this.a = b;
        this.b = go4Var;
    }

    @Override
    public final boolean d(int i, View view) {
        go4 go4Var = this.b;
        yn4 yn4Var = (yn4) go4Var.T.get(i);
        if (yn4Var != null && (view instanceof ewc)) {
            ewc ewcVar = (ewc) view;
            go4Var.J0(yn4Var, ewcVar.getName(), ewcVar.getCurrentObject(), yn4Var.g);
            return true;
        }
        return false;
    }

    @Override
    public final void y(ef efVar, int i) {
        byte b = this.a;
        go4 go4Var = this.b;
        switch (b) {
            case 0:
                go4Var.E0();
                return;
            case 1:
            default:
                go4Var.finishFragment();
                return;
            case 2:
                ef efVar2 = null;
                if (go4Var.getParentActivity() != null) {
                    ef efVar3 = new ef(3, null, go4Var.getParentActivity());
                    efVar3.m0 = false;
                    efVar3.show();
                    efVar2 = efVar3;
                }
                TLMethod_messages_updateDialogFilter tLMethod_messages_updateDialogFilter = new TLMethod_messages_updateDialogFilter();
                tLMethod_messages_updateDialogFilter.id = go4Var.r.a;
                go4Var.getConnectionsManager().sendRequest(tLMethod_messages_updateDialogFilter, new q34(go4Var, efVar2, (byte) 3));
                return;
            case 3:
                go4Var.E0();
                return;
        }
    }
}
