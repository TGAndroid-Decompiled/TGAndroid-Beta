package defpackage;

import org.telegram.messenger.voip.Instance;
public final class uu9 implements Instance.OnStateUpdatedListener {
    public final wu9 a;

    public uu9(wu9 wu9Var) {
        this.a = wu9Var;
    }

    @Override
    public final void onStateUpdated(int i, boolean z) {
        ae4.b("[LivePlayer] connectionState = " + i);
        wu9 wu9Var = this.a;
        boolean z2 = true;
        if (i != 3 && i != 1 && i != 2) {
            z2 = false;
        }
        if (wu9Var.G == z2) {
            return;
        }
        wu9Var.G = z2;
        gl.d3(new bd6(wu9Var, (byte) 3));
    }
}
