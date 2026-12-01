package defpackage;

import org.telegram.messenger.voip.Instance;
public final class ru9 implements Instance.OnStateUpdatedListener {
    public final tu9 a;

    public ru9(tu9 tu9Var) {
        this.a = tu9Var;
    }

    @Override
    public final void onStateUpdated(int i, boolean z) {
        zd4.b("[LivePlayer] connectionState = " + i);
        tu9 tu9Var = this.a;
        boolean z2 = true;
        if (i != 3 && i != 1 && i != 2) {
            z2 = false;
        }
        if (tu9Var.G == z2) {
            return;
        }
        tu9Var.G = z2;
        gl.d3(new ad6(tu9Var, (byte) 3));
    }
}
