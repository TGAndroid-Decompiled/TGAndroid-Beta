package defpackage;

import org.telegram.messenger.voip.Instance;
public final class lv9 implements Instance.OnStateUpdatedListener {
    public final nv9 a;

    public lv9(nv9 nv9Var) {
        this.a = nv9Var;
    }

    @Override
    public final void onStateUpdated(int i, boolean z) {
        ve4.b("[LivePlayer] connectionState = " + i);
        nv9 nv9Var = this.a;
        boolean z2 = true;
        if (i != 3 && i != 1 && i != 2) {
            z2 = false;
        }
        if (nv9Var.G == z2) {
            return;
        }
        nv9Var.G = z2;
        ol.d3(new vd6(nv9Var, (byte) 3));
    }
}
