package defpackage;

import android.app.Activity;
import org.telegram.tgnet.TLRPC;
public final class dr1 extends zb2 {
    public final gw1 O;

    public dr1(gw1 gw1Var, Activity activity, int i, TLRPC.Document document, cyb cybVar) {
        super(activity, i, document, cybVar);
        this.O = gw1Var;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        float y = getY();
        gw1 gw1Var = this.O;
        float y2 = gw1Var.g1.getY() + y;
        this.L = gw1Var.m1.getBackgroundSizeY();
        this.K = y2;
    }
}
