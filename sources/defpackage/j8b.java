package defpackage;

import android.widget.LinearLayout;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class j8b extends zm8 {
    public final cg0 a;
    public final LinearLayout b;
    public final long c;

    public j8b(cg0 cg0Var, LinearLayout linearLayout, long j) {
        this.a = cg0Var;
        this.b = linearLayout;
        this.c = j;
    }

    @Override
    public final boolean K() {
        return true;
    }

    @Override
    public final gn8 M(dc7 dc7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        cg0 cg0Var = this.a;
        ImageReceiver imageReceiver = cg0Var.getImageReceiver();
        int[] iArr = new int[2];
        cg0Var.getLocationInWindow(iArr);
        gn8 gn8Var = new gn8();
        gn8Var.b = iArr[0];
        gn8Var.c = iArr[1];
        gn8Var.d = this.b;
        gn8Var.m = null;
        gn8Var.a = imageReceiver;
        if (z) {
            gn8Var.e = imageReceiver.o();
        }
        gn8Var.h = imageReceiver.y();
        gn8Var.f = this.c;
        gn8Var.j = 0;
        gn8Var.i = 0;
        return gn8Var;
    }
}
