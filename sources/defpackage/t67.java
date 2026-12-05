package defpackage;

import android.view.ActionProvider;
public final class t67 implements ActionProvider.VisibilityListener {
    public final ActionProvider a;
    public qj4 b;

    public t67(w67 w67Var, ActionProvider actionProvider) {
        this.a = actionProvider;
    }

    @Override
    public final void onActionProviderVisibilityChanged(boolean z) {
        qj4 qj4Var = this.b;
        if (qj4Var != null) {
            o67 o67Var = ((s67) qj4Var.b).n;
            o67Var.h = true;
            o67Var.p(true);
        }
    }
}
