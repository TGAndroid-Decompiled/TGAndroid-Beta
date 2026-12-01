package defpackage;

import android.widget.LinearLayout;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class k3b extends kh8 {
    public final ne0 a;
    public final LinearLayout b;
    public final long c;

    public k3b(ne0 ne0Var, LinearLayout linearLayout, long j) {
        this.a = ne0Var;
        this.b = linearLayout;
        this.c = j;
    }

    @Override
    public final boolean K() {
        return true;
    }

    @Override
    public final rh8 M(a87 a87Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        ne0 ne0Var = this.a;
        ImageReceiver imageReceiver = ne0Var.getImageReceiver();
        int[] iArr = new int[2];
        ne0Var.getLocationInWindow(iArr);
        rh8 rh8Var = new rh8();
        rh8Var.b = iArr[0];
        rh8Var.c = iArr[1];
        rh8Var.d = this.b;
        rh8Var.m = null;
        rh8Var.a = imageReceiver;
        if (z) {
            rh8Var.e = imageReceiver.p();
        }
        rh8Var.h = imageReceiver.z();
        rh8Var.f = this.c;
        rh8Var.j = 0;
        rh8Var.i = 0;
        return rh8Var;
    }
}
