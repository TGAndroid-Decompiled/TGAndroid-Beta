package defpackage;

import android.view.ActionProvider;
public final class vf7 implements ActionProvider.VisibilityListener {
    public final ActionProvider a;
    public lo4 b;

    public vf7(yf7 yf7Var, ActionProvider actionProvider) {
        this.a = actionProvider;
    }

    @Override
    public final void onActionProviderVisibilityChanged(boolean z) {
        lo4 lo4Var = this.b;
        if (lo4Var != null) {
            qf7 qf7Var = ((uf7) lo4Var.b).n;
            qf7Var.h = true;
            qf7Var.p(true);
        }
    }
}
