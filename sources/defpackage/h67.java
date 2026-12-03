package defpackage;

import android.view.ActionProvider;
public final class h67 implements ActionProvider.VisibilityListener {
    public final ActionProvider a;
    public fj4 b;

    public h67(k67 k67Var, ActionProvider actionProvider) {
        this.a = actionProvider;
    }

    @Override
    public final void onActionProviderVisibilityChanged(boolean z) {
        fj4 fj4Var = this.b;
        if (fj4Var != null) {
            c67 c67Var = ((g67) fj4Var.b).n;
            c67Var.h = true;
            c67Var.p(true);
        }
    }
}
