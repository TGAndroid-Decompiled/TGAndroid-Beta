package defpackage;

import android.widget.LinearLayout;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class q6b extends hl8 {
    public final cg0 a;
    public final LinearLayout b;
    public final long c;

    public q6b(cg0 cg0Var, LinearLayout linearLayout, long j) {
        this.a = cg0Var;
        this.b = linearLayout;
        this.c = j;
    }

    @Override
    public final boolean K() {
        return true;
    }

    @Override
    public final ol8 M(xa7 xa7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        cg0 cg0Var = this.a;
        ImageReceiver imageReceiver = cg0Var.getImageReceiver();
        int[] iArr = new int[2];
        cg0Var.getLocationInWindow(iArr);
        ol8 ol8Var = new ol8();
        ol8Var.b = iArr[0];
        ol8Var.c = iArr[1];
        ol8Var.d = this.b;
        ol8Var.m = null;
        ol8Var.a = imageReceiver;
        if (z) {
            ol8Var.e = imageReceiver.o();
        }
        ol8Var.h = imageReceiver.y();
        ol8Var.f = this.c;
        ol8Var.j = 0;
        ol8Var.i = 0;
        return ol8Var;
    }
}
