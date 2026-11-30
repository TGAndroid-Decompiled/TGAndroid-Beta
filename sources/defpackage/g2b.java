package defpackage;

import android.widget.LinearLayout;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class g2b extends gg8 {
    public final de0 a;
    public final LinearLayout b;
    public final long c;

    public g2b(de0 de0Var, LinearLayout linearLayout, long j) {
        this.a = de0Var;
        this.b = linearLayout;
        this.c = j;
    }

    @Override
    public final boolean K() {
        return true;
    }

    @Override
    public final ng8 M(a77 a77Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        de0 de0Var = this.a;
        ImageReceiver imageReceiver = de0Var.getImageReceiver();
        int[] iArr = new int[2];
        de0Var.getLocationInWindow(iArr);
        ng8 ng8Var = new ng8();
        ng8Var.b = iArr[0];
        ng8Var.c = iArr[1];
        ng8Var.d = this.b;
        ng8Var.m = null;
        ng8Var.a = imageReceiver;
        if (z) {
            ng8Var.e = imageReceiver.p();
        }
        ng8Var.h = imageReceiver.z();
        ng8Var.f = this.c;
        ng8Var.j = 0;
        ng8Var.i = 0;
        return ng8Var;
    }
}
