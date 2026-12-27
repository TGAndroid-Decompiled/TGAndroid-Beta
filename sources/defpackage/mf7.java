package defpackage;

import android.view.ActionProvider;
public final class mf7 implements ActionProvider.VisibilityListener {
    public final ActionProvider a;
    public kc5 b;

    public mf7(pf7 pf7Var, ActionProvider actionProvider) {
        this.a = actionProvider;
    }

    @Override
    public final void onActionProviderVisibilityChanged(boolean z) {
        kc5 kc5Var = this.b;
        if (kc5Var != null) {
            hf7 hf7Var = ((lf7) kc5Var.b).n;
            hf7Var.h = true;
            hf7Var.p(true);
        }
    }
}
