package defpackage;

import org.telegram.messenger.voip.Instance;
public final class ay9 implements Instance.OnStateUpdatedListener {
    public final cy9 a;

    public ay9(cy9 cy9Var) {
        this.a = cy9Var;
    }

    @Override
    public final void onStateUpdated(int i, boolean z) {
        mf4.b("[LivePlayer] connectionState = " + i);
        cy9 cy9Var = this.a;
        boolean z2 = true;
        if (i != 3 && i != 1 && i != 2) {
            z2 = false;
        }
        if (cy9Var.G == z2) {
            return;
        }
        cy9Var.G = z2;
        bm.f3(new qf6(cy9Var, (byte) 3));
    }
}
