package defpackage;

import android.app.Activity;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.UndoView;
public final class lt1 extends p05 {
    public final ov1 i1;

    public lt1(ov1 ov1Var, Activity activity, e eVar) {
        super(activity, eVar);
        this.i1 = ov1Var;
    }

    @Override
    public final void y0() {
        ov1 ov1Var = this.i1;
        ov1Var.h6();
        UndoView undoView = ov1Var.N3;
        if (undoView == null) {
            return;
        }
        undoView.j(75, 0L, null);
        ov1Var.getMessagesController().v4(ov1Var.l6, "CONVERT_GIGAGROUP");
    }

    @Override
    public final void z0() {
        ov1 ov1Var = this.i1;
        ov1Var.getMessagesController().Q(ov1Var.getParentActivity(), ov1Var.e, ov1Var, new fe1(this, (byte) 10));
    }
}
