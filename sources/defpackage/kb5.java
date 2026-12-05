package defpackage;

import org.telegram.ui.LaunchActivity;
public final class kb5 extends wz8 {
    public final nd5 t1;

    public kb5(nd5 nd5Var, LaunchActivity launchActivity, gc5 gc5Var, vc5 vc5Var, jb5 jb5Var) {
        super(launchActivity, gc5Var, vc5Var, jb5Var);
        this.t1 = nd5Var;
    }

    @Override
    public final void invalidate() {
        super.invalidate();
        this.t1.b.invalidate();
    }
}
