package defpackage;

import android.view.ActionProvider;
public final class d87 implements ActionProvider.VisibilityListener {
    public final ActionProvider a;
    public so4 b;

    public d87(g87 g87Var, ActionProvider actionProvider) {
        this.a = actionProvider;
    }

    @Override
    public final void onActionProviderVisibilityChanged(boolean z) {
        so4 so4Var = this.b;
        if (so4Var != null) {
            y77 y77Var = ((c87) so4Var.b).n;
            y77Var.h = true;
            y77Var.p(true);
        }
    }
}
