package defpackage;

import android.widget.LinearLayout;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class uhb extends st8 {
    public final vg0 a;
    public final LinearLayout b;
    public final long c;

    public uhb(vg0 vg0Var, LinearLayout linearLayout, long j) {
        this.a = vg0Var;
        this.b = linearLayout;
        this.c = j;
    }

    @Override
    public final boolean K() {
        return true;
    }

    @Override
    public final zt8 M(vh7 vh7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        vg0 vg0Var = this.a;
        ImageReceiver imageReceiver = vg0Var.getImageReceiver();
        int[] iArr = new int[2];
        vg0Var.getLocationInWindow(iArr);
        zt8 zt8Var = new zt8();
        zt8Var.b = iArr[0];
        zt8Var.c = iArr[1];
        zt8Var.d = this.b;
        zt8Var.m = null;
        zt8Var.a = imageReceiver;
        if (z) {
            zt8Var.e = imageReceiver.o();
        }
        zt8Var.h = imageReceiver.y();
        zt8Var.f = this.c;
        zt8Var.j = 0;
        zt8Var.i = 0;
        return zt8Var;
    }
}
