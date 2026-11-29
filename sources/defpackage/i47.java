package defpackage;

import android.view.ActionProvider;
public final class i47 implements ActionProvider.VisibilityListener {
    public final ActionProvider a;
    public tk3 b;

    public i47(l47 l47Var, ActionProvider actionProvider) {
        this.a = actionProvider;
    }

    @Override
    public final void onActionProviderVisibilityChanged(boolean z) {
        tk3 tk3Var = this.b;
        if (tk3Var != null) {
            d47 d47Var = ((h47) tk3Var.b).n;
            d47Var.h = true;
            d47Var.p(true);
        }
    }
}
