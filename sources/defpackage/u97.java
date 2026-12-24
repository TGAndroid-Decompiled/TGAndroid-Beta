package defpackage;

import android.view.ActionProvider;
public final class u97 implements ActionProvider.VisibilityListener {
    public final ActionProvider a;
    public gm3 b;

    public u97(x97 x97Var, ActionProvider actionProvider) {
        this.a = actionProvider;
    }

    @Override
    public final void onActionProviderVisibilityChanged(boolean z) {
        gm3 gm3Var = this.b;
        if (gm3Var != null) {
            p97 p97Var = ((t97) gm3Var.b).n;
            p97Var.h = true;
            p97Var.p(true);
        }
    }
}
