package defpackage;

import android.app.Activity;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.UndoView;
public final class eu1 extends e35 {
    public final hw1 i1;

    public eu1(hw1 hw1Var, Activity activity, e eVar) {
        super(activity, eVar);
        this.i1 = hw1Var;
    }

    @Override
    public final void y0() {
        hw1 hw1Var = this.i1;
        hw1Var.j6();
        UndoView undoView = hw1Var.N3;
        if (undoView == null) {
            return;
        }
        undoView.j(75, 0L, null);
        hw1Var.getMessagesController().w4(hw1Var.l6, "CONVERT_GIGAGROUP");
    }

    @Override
    public final void z0() {
        hw1 hw1Var = this.i1;
        hw1Var.getMessagesController().Q(hw1Var.getParentActivity(), hw1Var.e, hw1Var, new bf1(this, (byte) 10));
    }
}
