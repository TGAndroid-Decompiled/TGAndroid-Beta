package defpackage;

import android.view.View;
import org.telegram.tlgen.TLMethod_messages_updateDialogFilter;
public final class cn4 implements we, kn9 {
    public final byte a;
    public final eo4 b;

    public cn4(eo4 eo4Var, byte b) {
        this.a = b;
        this.b = eo4Var;
    }

    @Override
    public final boolean d(int i, View view) {
        eo4 eo4Var = this.b;
        wn4 wn4Var = (wn4) eo4Var.T.get(i);
        if (wn4Var != null && (view instanceof vuc)) {
            vuc vucVar = (vuc) view;
            eo4Var.J0(wn4Var, vucVar.getName(), vucVar.getCurrentObject(), wn4Var.g);
            return true;
        }
        return false;
    }

    @Override
    public final void y(ef efVar, int i) {
        byte b = this.a;
        eo4 eo4Var = this.b;
        switch (b) {
            case 0:
                eo4Var.E0();
                return;
            case 1:
            default:
                eo4Var.finishFragment();
                return;
            case 2:
                ef efVar2 = null;
                if (eo4Var.getParentActivity() != null) {
                    ef efVar3 = new ef(3, null, eo4Var.getParentActivity());
                    efVar3.m0 = false;
                    efVar3.show();
                    efVar2 = efVar3;
                }
                TLMethod_messages_updateDialogFilter tLMethod_messages_updateDialogFilter = new TLMethod_messages_updateDialogFilter();
                tLMethod_messages_updateDialogFilter.id = eo4Var.r.a;
                eo4Var.getConnectionsManager().sendRequest(tLMethod_messages_updateDialogFilter, new o34(eo4Var, efVar2, (byte) 3));
                return;
            case 3:
                eo4Var.E0();
                return;
        }
    }
}
