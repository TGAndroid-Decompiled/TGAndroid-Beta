package defpackage;

import android.widget.LinearLayout;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class u6b extends xk8 {
    public final lf0 a;
    public final LinearLayout b;
    public final long c;

    public u6b(lf0 lf0Var, LinearLayout linearLayout, long j) {
        this.a = lf0Var;
        this.b = linearLayout;
        this.c = j;
    }

    @Override
    public final boolean K() {
        return true;
    }

    @Override
    public final el8 M(pa7 pa7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        lf0 lf0Var = this.a;
        ImageReceiver imageReceiver = lf0Var.getImageReceiver();
        int[] iArr = new int[2];
        lf0Var.getLocationInWindow(iArr);
        el8 el8Var = new el8();
        el8Var.b = iArr[0];
        el8Var.c = iArr[1];
        el8Var.d = this.b;
        el8Var.m = null;
        el8Var.a = imageReceiver;
        if (z) {
            el8Var.e = imageReceiver.p();
        }
        el8Var.h = imageReceiver.z();
        el8Var.f = this.c;
        el8Var.j = 0;
        el8Var.i = 0;
        return el8Var;
    }
}
