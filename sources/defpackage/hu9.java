package defpackage;

import org.telegram.messenger.voip.Instance;
public final class hu9 implements Instance.OnStateUpdatedListener {
    public final iu9 a;

    public hu9(iu9 iu9Var) {
        this.a = iu9Var;
    }

    @Override
    public final void onStateUpdated(int i, boolean z) {
        qe4.b("[LivePlayer] connectionState = " + i);
        iu9 iu9Var = this.a;
        boolean z2 = true;
        if (i != 3 && i != 1 && i != 2) {
            z2 = false;
        }
        if (iu9Var.J == z2) {
            return;
        }
        iu9Var.J = z2;
        pm.h3(new gd6(iu9Var, (byte) 3));
    }
}
