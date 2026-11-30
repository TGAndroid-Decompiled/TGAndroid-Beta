package defpackage;

import org.telegram.messenger.voip.Instance;
public final class ls9 implements Instance.OnStateUpdatedListener {
    public final ns9 a;

    public ls9(ns9 ns9Var) {
        this.a = ns9Var;
    }

    @Override
    public final void onStateUpdated(int i, boolean z) {
        yc4.b("[LivePlayer] connectionState = " + i);
        ns9 ns9Var = this.a;
        boolean z2 = true;
        if (i != 3 && i != 1 && i != 2) {
            z2 = false;
        }
        if (ns9Var.G == z2) {
            return;
        }
        ns9Var.G = z2;
        gl.d3(new ya6(ns9Var, (byte) 3));
    }
}
