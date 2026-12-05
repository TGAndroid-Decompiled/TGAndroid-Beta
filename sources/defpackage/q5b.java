package defpackage;

import android.widget.LinearLayout;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class q5b extends ij8 {
    public final bf0 a;
    public final LinearLayout b;
    public final long c;

    public q5b(bf0 bf0Var, LinearLayout linearLayout, long j) {
        this.a = bf0Var;
        this.b = linearLayout;
        this.c = j;
    }

    @Override
    public final boolean K() {
        return true;
    }

    @Override
    public final pj8 M(e97 e97Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        bf0 bf0Var = this.a;
        ImageReceiver imageReceiver = bf0Var.getImageReceiver();
        int[] iArr = new int[2];
        bf0Var.getLocationInWindow(iArr);
        pj8 pj8Var = new pj8();
        pj8Var.b = iArr[0];
        pj8Var.c = iArr[1];
        pj8Var.d = this.b;
        pj8Var.m = null;
        pj8Var.a = imageReceiver;
        if (z) {
            pj8Var.e = imageReceiver.p();
        }
        pj8Var.h = imageReceiver.z();
        pj8Var.f = this.c;
        pj8Var.j = 0;
        pj8Var.i = 0;
        return pj8Var;
    }
}
