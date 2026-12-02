package defpackage;

import android.view.ActionProvider;
public final class i67 implements ActionProvider.VisibilityListener {
    public final ActionProvider a;
    public gj4 b;

    public i67(l67 l67Var, ActionProvider actionProvider) {
        this.a = actionProvider;
    }

    @Override
    public final void onActionProviderVisibilityChanged(boolean z) {
        gj4 gj4Var = this.b;
        if (gj4Var != null) {
            d67 d67Var = ((h67) gj4Var.b).n;
            d67Var.h = true;
            d67Var.p(true);
        }
    }
}
