package defpackage;

import android.app.Activity;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.UndoView;
public final class sv1 extends e95 {
    public final wx1 l1;

    public sv1(wx1 wx1Var, Activity activity, e eVar) {
        super(activity, eVar);
        this.l1 = wx1Var;
    }

    @Override
    public final void A0() {
        wx1 wx1Var = this.l1;
        wx1Var.getMessagesController().Q(wx1Var.getParentActivity(), wx1Var.e, wx1Var, new ye1(this, (byte) 11));
    }

    @Override
    public final void z0() {
        wx1 wx1Var = this.l1;
        wx1Var.o6();
        UndoView undoView = wx1Var.R3;
        if (undoView == null) {
            return;
        }
        undoView.j(75, 0L, null);
        wx1Var.getMessagesController().B4(wx1Var.p6, "CONVERT_GIGAGROUP");
    }
}
