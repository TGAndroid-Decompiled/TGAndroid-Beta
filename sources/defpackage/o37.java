package defpackage;

import android.view.ActionProvider;
public final class o37 implements ActionProvider.VisibilityListener {
    public final ActionProvider a;
    public ui4 b;

    public o37(r37 r37Var, ActionProvider actionProvider) {
        this.a = actionProvider;
    }

    @Override
    public final void onActionProviderVisibilityChanged(boolean z) {
        ui4 ui4Var = this.b;
        if (ui4Var != null) {
            j37 j37Var = ((n37) ui4Var.b).n;
            j37Var.h = true;
            j37Var.p(true);
        }
    }
}
