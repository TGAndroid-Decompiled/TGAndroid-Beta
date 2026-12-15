package defpackage;

import android.app.Activity;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.UndoView;
public final class eu1 extends s35 {
    public final gw1 i1;

    public eu1(gw1 gw1Var, Activity activity, e eVar) {
        super(activity, eVar);
        this.i1 = gw1Var;
    }

    @Override
    public final void y0() {
        gw1 gw1Var = this.i1;
        gw1Var.h6();
        UndoView undoView = gw1Var.N3;
        if (undoView == null) {
            return;
        }
        undoView.j(75, 0L, null);
        gw1Var.getMessagesController().w4(gw1Var.l6, "CONVERT_GIGAGROUP");
    }

    @Override
    public final void z0() {
        gw1 gw1Var = this.i1;
        gw1Var.getMessagesController().Q(gw1Var.getParentActivity(), gw1Var.e, gw1Var, new ff1(this, (byte) 9));
    }
}
