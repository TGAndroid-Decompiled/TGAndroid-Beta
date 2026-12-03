package defpackage;

import org.telegram.messenger.voip.Instance;
public final class kv9 implements Instance.OnStateUpdatedListener {
    public final mv9 a;

    public kv9(mv9 mv9Var) {
        this.a = mv9Var;
    }

    @Override
    public final void onStateUpdated(int i, boolean z) {
        ue4.b("[LivePlayer] connectionState = " + i);
        mv9 mv9Var = this.a;
        boolean z2 = true;
        if (i != 3 && i != 1 && i != 2) {
            z2 = false;
        }
        if (mv9Var.G == z2) {
            return;
        }
        mv9Var.G = z2;
        ol.d3(new ud6(mv9Var, (byte) 3));
    }
}
