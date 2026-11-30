package defpackage;

import org.telegram.messenger.voip.Instance;
public final class st9 implements Instance.OnStateUpdatedListener {
    public final ut9 a;

    public st9(ut9 ut9Var) {
        this.a = ut9Var;
    }

    @Override
    public final void onStateUpdated(int i, boolean z) {
        ed4.b("[LivePlayer] connectionState = " + i);
        ut9 ut9Var = this.a;
        boolean z2 = true;
        if (i != 3 && i != 1 && i != 2) {
            z2 = false;
        }
        if (ut9Var.G == z2) {
            return;
        }
        ut9Var.G = z2;
        hl.d3(new dc6(ut9Var, (byte) 3));
    }
}
