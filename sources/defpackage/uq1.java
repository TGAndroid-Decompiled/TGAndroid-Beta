package defpackage;

import android.app.Activity;
import org.telegram.tgnet.TLRPC;
public final class uq1 extends cb2 {
    public final zv1 N;

    public uq1(zv1 zv1Var, Activity activity, int i, TLRPC.Document document, wqb wqbVar) {
        super(activity, i, document, wqbVar);
        this.N = zv1Var;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        float y = getY();
        zv1 zv1Var = this.N;
        float y2 = zv1Var.g1.getY() + y;
        this.K = zv1Var.m1.getBackgroundSizeY();
        this.J = y2;
    }
}
