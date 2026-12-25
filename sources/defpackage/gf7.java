package defpackage;

import android.view.ActionProvider;
public final class gf7 implements ActionProvider.VisibilityListener {
    public final ActionProvider a;
    public jo4 b;

    public gf7(jf7 jf7Var, ActionProvider actionProvider) {
        this.a = actionProvider;
    }

    @Override
    public final void onActionProviderVisibilityChanged(boolean z) {
        jo4 jo4Var = this.b;
        if (jo4Var != null) {
            bf7 bf7Var = ((ff7) jo4Var.b).n;
            bf7Var.h = true;
            bf7Var.p(true);
        }
    }
}
