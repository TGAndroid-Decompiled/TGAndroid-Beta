package defpackage;

import android.app.Activity;
import org.telegram.tgnet.TLRPC;
public final class vq1 extends nb2 {
    public final bw1 N;

    public vq1(bw1 bw1Var, Activity activity, int i, TLRPC.Document document, hvb hvbVar) {
        super(activity, i, document, hvbVar);
        this.N = bw1Var;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        float y = getY();
        bw1 bw1Var = this.N;
        float y2 = bw1Var.g1.getY() + y;
        this.K = bw1Var.m1.getBackgroundSizeY();
        this.J = y2;
    }
}
