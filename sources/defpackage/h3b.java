package defpackage;

import android.widget.LinearLayout;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class h3b extends hh8 {
    public final ne0 a;
    public final LinearLayout b;
    public final long c;

    public h3b(ne0 ne0Var, LinearLayout linearLayout, long j) {
        this.a = ne0Var;
        this.b = linearLayout;
        this.c = j;
    }

    @Override
    public final boolean K() {
        return true;
    }

    @Override
    public final oh8 M(z77 z77Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        ne0 ne0Var = this.a;
        ImageReceiver imageReceiver = ne0Var.getImageReceiver();
        int[] iArr = new int[2];
        ne0Var.getLocationInWindow(iArr);
        oh8 oh8Var = new oh8();
        oh8Var.b = iArr[0];
        oh8Var.c = iArr[1];
        oh8Var.d = this.b;
        oh8Var.m = null;
        oh8Var.a = imageReceiver;
        if (z) {
            oh8Var.e = imageReceiver.p();
        }
        oh8Var.h = imageReceiver.z();
        oh8Var.f = this.c;
        oh8Var.j = 0;
        oh8Var.i = 0;
        return oh8Var;
    }
}
