package defpackage;

import android.view.ActionProvider;
public final class q47 implements ActionProvider.VisibilityListener {
    public final ActionProvider a;
    public yj3 b;

    public q47(t47 t47Var, ActionProvider actionProvider) {
        this.a = actionProvider;
    }

    @Override
    public final void onActionProviderVisibilityChanged(boolean z) {
        yj3 yj3Var = this.b;
        if (yj3Var != null) {
            l47 l47Var = ((p47) yj3Var.b).n;
            l47Var.h = true;
            l47Var.p(true);
        }
    }
}
