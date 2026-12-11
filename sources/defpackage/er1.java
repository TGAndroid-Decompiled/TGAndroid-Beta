package defpackage;

import android.app.Activity;
import org.telegram.tgnet.TLRPC;
public final class er1 extends vb2 {
    public final hw1 N;

    public er1(hw1 hw1Var, Activity activity, int i, TLRPC.Document document, ewb ewbVar) {
        super(activity, i, document, ewbVar);
        this.N = hw1Var;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        float y = getY();
        hw1 hw1Var = this.N;
        float y2 = hw1Var.g1.getY() + y;
        this.K = hw1Var.m1.getBackgroundSizeY();
        this.J = y2;
    }
}
