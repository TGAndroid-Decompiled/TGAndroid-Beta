package defpackage;

import org.telegram.messenger.voip.Instance;
public final class ts9 implements Instance.OnStateUpdatedListener {
    public final vs9 a;

    public ts9(vs9 vs9Var) {
        this.a = vs9Var;
    }

    @Override
    public final void onStateUpdated(int i, boolean z) {
        fd4.b("[LivePlayer] connectionState = " + i);
        vs9 vs9Var = this.a;
        boolean z2 = true;
        if (i != 3 && i != 1 && i != 2) {
            z2 = false;
        }
        if (vs9Var.G == z2) {
            return;
        }
        vs9Var.G = z2;
        hm.c3(new ub6(vs9Var, (byte) 3));
    }
}
