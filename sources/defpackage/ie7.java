package defpackage;

import android.view.ActionProvider;
public final class ie7 implements ActionProvider.VisibilityListener {
    public final ActionProvider a;
    public hn4 b;

    public ie7(le7 le7Var, ActionProvider actionProvider) {
        this.a = actionProvider;
    }

    @Override
    public final void onActionProviderVisibilityChanged(boolean z) {
        hn4 hn4Var = this.b;
        if (hn4Var != null) {
            de7 de7Var = ((he7) hn4Var.b).n;
            de7Var.h = true;
            de7Var.p(true);
        }
    }
}
