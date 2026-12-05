package defpackage;

import org.telegram.messenger.voip.Instance;
public final class sw9 implements Instance.OnStateUpdatedListener {
    public final uw9 a;

    public sw9(uw9 uw9Var) {
        this.a = uw9Var;
    }

    @Override
    public final void onStateUpdated(int i, boolean z) {
        ef4.b("[LivePlayer] connectionState = " + i);
        uw9 uw9Var = this.a;
        boolean z2 = true;
        if (i != 3 && i != 1 && i != 2) {
            z2 = false;
        }
        if (uw9Var.G == z2) {
            return;
        }
        uw9Var.G = z2;
        pl.e3(new ge6(uw9Var, (byte) 3));
    }
}
