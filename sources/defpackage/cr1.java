package defpackage;

import android.app.Activity;
import org.telegram.tgnet.TLRPC;
public final class cr1 extends sb2 {
    public final gw1 N;

    public cr1(gw1 gw1Var, Activity activity, int i, TLRPC.Document document, nvb nvbVar) {
        super(activity, i, document, nvbVar);
        this.N = gw1Var;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        float y = getY();
        gw1 gw1Var = this.N;
        float y2 = gw1Var.g1.getY() + y;
        this.K = gw1Var.m1.getBackgroundSizeY();
        this.J = y2;
    }
}
