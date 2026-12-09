package defpackage;

import android.app.Activity;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.UndoView;
public final class hu1 extends e35 {
    public final kw1 i1;

    public hu1(kw1 kw1Var, Activity activity, e eVar) {
        super(activity, eVar);
        this.i1 = kw1Var;
    }

    @Override
    public final void y0() {
        kw1 kw1Var = this.i1;
        kw1Var.i6();
        UndoView undoView = kw1Var.N3;
        if (undoView == null) {
            return;
        }
        undoView.j(75, 0L, null);
        kw1Var.getMessagesController().w4(kw1Var.l6, "CONVERT_GIGAGROUP");
    }

    @Override
    public final void z0() {
        kw1 kw1Var = this.i1;
        kw1Var.getMessagesController().Q(kw1Var.getParentActivity(), kw1Var.e, kw1Var, new cf1(this, (byte) 10));
    }
}
