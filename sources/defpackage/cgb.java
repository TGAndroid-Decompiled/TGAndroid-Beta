package defpackage;

import android.widget.LinearLayout;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class cgb extends js8 {
    public final xf0 a;
    public final LinearLayout b;
    public final long c;

    public cgb(xf0 xf0Var, LinearLayout linearLayout, long j) {
        this.a = xf0Var;
        this.b = linearLayout;
        this.c = j;
    }

    @Override
    public final boolean K() {
        return true;
    }

    @Override
    public final qs8 M(ug7 ug7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        xf0 xf0Var = this.a;
        ImageReceiver imageReceiver = xf0Var.getImageReceiver();
        int[] iArr = new int[2];
        xf0Var.getLocationInWindow(iArr);
        qs8 qs8Var = new qs8();
        qs8Var.b = iArr[0];
        qs8Var.c = iArr[1];
        qs8Var.d = this.b;
        qs8Var.m = null;
        qs8Var.a = imageReceiver;
        if (z) {
            qs8Var.e = imageReceiver.o();
        }
        qs8Var.h = imageReceiver.y();
        qs8Var.f = this.c;
        qs8Var.j = 0;
        qs8Var.i = 0;
        return qs8Var;
    }
}
