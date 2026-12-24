package defpackage;

import android.widget.LinearLayout;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class cab extends kn8 {
    public final mf0 a;
    public final LinearLayout b;
    public final long c;

    public cab(mf0 mf0Var, LinearLayout linearLayout, long j) {
        this.a = mf0Var;
        this.b = linearLayout;
        this.c = j;
    }

    @Override
    public final boolean K() {
        return true;
    }

    @Override
    public final rn8 M(fc7 fc7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        mf0 mf0Var = this.a;
        ImageReceiver imageReceiver = mf0Var.getImageReceiver();
        int[] iArr = new int[2];
        mf0Var.getLocationInWindow(iArr);
        rn8 rn8Var = new rn8();
        rn8Var.b = iArr[0];
        rn8Var.c = iArr[1];
        rn8Var.d = this.b;
        rn8Var.m = null;
        rn8Var.a = imageReceiver;
        if (z) {
            rn8Var.e = imageReceiver.o();
        }
        rn8Var.h = imageReceiver.y();
        rn8Var.f = this.c;
        rn8Var.j = 0;
        rn8Var.i = 0;
        return rn8Var;
    }
}
