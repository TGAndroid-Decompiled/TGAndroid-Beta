package defpackage;

import org.telegram.messenger.voip.Instance;
public final class cz9 implements Instance.OnStateUpdatedListener {
    public final ez9 a;

    public cz9(ez9 ez9Var) {
        this.a = ez9Var;
    }

    @Override
    public final void onStateUpdated(int i, boolean z) {
        cg4.b("[LivePlayer] connectionState = " + i);
        ez9 ez9Var = this.a;
        boolean z2 = true;
        if (i != 3 && i != 1 && i != 2) {
            z2 = false;
        }
        if (ez9Var.G == z2) {
            return;
        }
        ez9Var.G = z2;
        bm.f3(new qg6(ez9Var, (byte) 3));
    }
}
