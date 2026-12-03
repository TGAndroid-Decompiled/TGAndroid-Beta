package defpackage;

import android.view.ActionProvider;
public final class j67 implements ActionProvider.VisibilityListener {
    public final ActionProvider a;
    public gj4 b;

    public j67(m67 m67Var, ActionProvider actionProvider) {
        this.a = actionProvider;
    }

    @Override
    public final void onActionProviderVisibilityChanged(boolean z) {
        gj4 gj4Var = this.b;
        if (gj4Var != null) {
            e67 e67Var = ((i67) gj4Var.b).n;
            e67Var.h = true;
            e67Var.p(true);
        }
    }
}
