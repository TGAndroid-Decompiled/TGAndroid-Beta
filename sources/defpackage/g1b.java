package defpackage;

import android.widget.LinearLayout;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class g1b extends if8 {
    public final df0 a;
    public final LinearLayout b;
    public final long c;

    public g1b(df0 df0Var, LinearLayout linearLayout, long j) {
        this.a = df0Var;
        this.b = linearLayout;
        this.c = j;
    }

    @Override
    public final boolean K() {
        return true;
    }

    @Override
    public final pf8 M(s67 s67Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        df0 df0Var = this.a;
        ImageReceiver imageReceiver = df0Var.getImageReceiver();
        int[] iArr = new int[2];
        df0Var.getLocationInWindow(iArr);
        pf8 pf8Var = new pf8();
        pf8Var.b = iArr[0];
        pf8Var.c = iArr[1];
        pf8Var.d = this.b;
        pf8Var.m = null;
        pf8Var.a = imageReceiver;
        if (z) {
            pf8Var.e = imageReceiver.p();
        }
        pf8Var.h = imageReceiver.z();
        pf8Var.f = this.c;
        pf8Var.j = 0;
        pf8Var.i = 0;
        return pf8Var;
    }
}
