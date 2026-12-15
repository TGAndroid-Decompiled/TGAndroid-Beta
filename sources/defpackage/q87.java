package defpackage;

import android.view.ActionProvider;
public final class q87 implements ActionProvider.VisibilityListener {
    public final ActionProvider a;
    public yl4 b;

    public q87(t87 t87Var, ActionProvider actionProvider) {
        this.a = actionProvider;
    }

    @Override
    public final void onActionProviderVisibilityChanged(boolean z) {
        yl4 yl4Var = this.b;
        if (yl4Var != null) {
            l87 l87Var = ((p87) yl4Var.b).n;
            l87Var.h = true;
            l87Var.p(true);
        }
    }
}
