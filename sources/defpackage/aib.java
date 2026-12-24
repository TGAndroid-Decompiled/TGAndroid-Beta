package defpackage;

import android.widget.LinearLayout;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class aib extends wt8 {
    public final yg0 a;
    public final LinearLayout b;
    public final long c;

    public aib(yg0 yg0Var, LinearLayout linearLayout, long j) {
        this.a = yg0Var;
        this.b = linearLayout;
        this.c = j;
    }

    @Override
    public final boolean K() {
        return true;
    }

    @Override
    public final du8 M(fi7 fi7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        yg0 yg0Var = this.a;
        ImageReceiver imageReceiver = yg0Var.getImageReceiver();
        int[] iArr = new int[2];
        yg0Var.getLocationInWindow(iArr);
        du8 du8Var = new du8();
        du8Var.b = iArr[0];
        du8Var.c = iArr[1];
        du8Var.d = this.b;
        du8Var.m = null;
        du8Var.a = imageReceiver;
        if (z) {
            du8Var.e = imageReceiver.o();
        }
        du8Var.h = imageReceiver.y();
        du8Var.f = this.c;
        du8Var.j = 0;
        du8Var.i = 0;
        return du8Var;
    }
}
