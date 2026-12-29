package defpackage;

import android.view.ActionProvider;
public final class u97 implements ActionProvider.VisibilityListener {
    public final ActionProvider a;
    public be3 b;

    public u97(x97 x97Var, ActionProvider actionProvider) {
        this.a = actionProvider;
    }

    @Override
    public final void onActionProviderVisibilityChanged(boolean z) {
        be3 be3Var = this.b;
        if (be3Var != null) {
            p97 p97Var = ((t97) be3Var.b).n;
            p97Var.h = true;
            p97Var.p(true);
        }
    }
}
