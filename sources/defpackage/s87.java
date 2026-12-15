package defpackage;

import android.view.ActionProvider;
public final class s87 implements ActionProvider.VisibilityListener {
    public final ActionProvider a;
    public yl4 b;

    public s87(v87 v87Var, ActionProvider actionProvider) {
        this.a = actionProvider;
    }

    @Override
    public final void onActionProviderVisibilityChanged(boolean z) {
        yl4 yl4Var = this.b;
        if (yl4Var != null) {
            n87 n87Var = ((r87) yl4Var.b).n;
            n87Var.h = true;
            n87Var.p(true);
        }
    }
}
