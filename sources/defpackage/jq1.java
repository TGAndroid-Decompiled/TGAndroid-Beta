package defpackage;

import android.app.Activity;
import org.telegram.tgnet.TLRPC;
public final class jq1 extends ab2 {
    public final ov1 N;

    public jq1(ov1 ov1Var, Activity activity, int i, TLRPC.Document document, ysb ysbVar) {
        super(activity, i, document, ysbVar);
        this.N = ov1Var;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        float y = getY();
        ov1 ov1Var = this.N;
        float y2 = ov1Var.g1.getY() + y;
        this.K = ov1Var.m1.getBackgroundSizeY();
        this.J = y2;
    }
}
