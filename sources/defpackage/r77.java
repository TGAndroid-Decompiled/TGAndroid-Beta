package defpackage;

import android.view.ActionProvider;
public final class r77 implements ActionProvider.VisibilityListener {
    public final ActionProvider a;
    public fj4 b;

    public r77(u77 u77Var, ActionProvider actionProvider) {
        this.a = actionProvider;
    }

    @Override
    public final void onActionProviderVisibilityChanged(boolean z) {
        fj4 fj4Var = this.b;
        if (fj4Var != null) {
            m77 m77Var = ((q77) fj4Var.b).n;
            m77Var.h = true;
            m77Var.p(true);
        }
    }
}
