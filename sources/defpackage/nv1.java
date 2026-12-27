package defpackage;

import android.app.Activity;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.UndoView;
public final class nv1 extends a95 {
    public final rx1 l1;

    public nv1(rx1 rx1Var, Activity activity, e eVar) {
        super(activity, eVar);
        this.l1 = rx1Var;
    }

    @Override
    public final void A0() {
        rx1 rx1Var = this.l1;
        rx1Var.getMessagesController().Q(rx1Var.getParentActivity(), rx1Var.e, rx1Var, new ue1(this, (byte) 11));
    }

    @Override
    public final void z0() {
        rx1 rx1Var = this.l1;
        rx1Var.o6();
        UndoView undoView = rx1Var.R3;
        if (undoView == null) {
            return;
        }
        undoView.j(75, 0L, null);
        rx1Var.getMessagesController().C4(rx1Var.q6, "CONVERT_GIGAGROUP");
    }
}
