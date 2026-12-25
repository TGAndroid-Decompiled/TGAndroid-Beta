package defpackage;

import android.widget.LinearLayout;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class bhb extends ws8 {
    public final yg0 a;
    public final LinearLayout b;
    public final long c;

    public bhb(yg0 yg0Var, LinearLayout linearLayout, long j) {
        this.a = yg0Var;
        this.b = linearLayout;
        this.c = j;
    }

    @Override
    public final boolean K() {
        return true;
    }

    @Override
    public final dt8 M(qh7 qh7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        yg0 yg0Var = this.a;
        ImageReceiver imageReceiver = yg0Var.getImageReceiver();
        int[] iArr = new int[2];
        yg0Var.getLocationInWindow(iArr);
        dt8 dt8Var = new dt8();
        dt8Var.b = iArr[0];
        dt8Var.c = iArr[1];
        dt8Var.d = this.b;
        dt8Var.m = null;
        dt8Var.a = imageReceiver;
        if (z) {
            dt8Var.e = imageReceiver.o();
        }
        dt8Var.h = imageReceiver.y();
        dt8Var.f = this.c;
        dt8Var.j = 0;
        dt8Var.i = 0;
        return dt8Var;
    }
}
