package defpackage;

import android.app.Activity;
import org.telegram.tgnet.TLRPC;
public final class gr1 extends xb2 {
    public final kw1 N;

    public gr1(kw1 kw1Var, Activity activity, int i, TLRPC.Document document, iwb iwbVar) {
        super(activity, i, document, iwbVar);
        this.N = kw1Var;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        float y = getY();
        kw1 kw1Var = this.N;
        float y2 = kw1Var.g1.getY() + y;
        this.K = kw1Var.m1.getBackgroundSizeY();
        this.J = y2;
    }
}
