package defpackage;

import android.widget.LinearLayout;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class a1b extends ye8 {
    public final de0 a;
    public final LinearLayout b;
    public final long c;

    public a1b(de0 de0Var, LinearLayout linearLayout, long j) {
        this.a = de0Var;
        this.b = linearLayout;
        this.c = j;
    }

    @Override
    public final boolean K() {
        return true;
    }

    @Override
    public final ff8 M(y57 y57Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        de0 de0Var = this.a;
        ImageReceiver imageReceiver = de0Var.getImageReceiver();
        int[] iArr = new int[2];
        de0Var.getLocationInWindow(iArr);
        ff8 ff8Var = new ff8();
        ff8Var.b = iArr[0];
        ff8Var.c = iArr[1];
        ff8Var.d = this.b;
        ff8Var.m = null;
        ff8Var.a = imageReceiver;
        if (z) {
            ff8Var.e = imageReceiver.p();
        }
        ff8Var.h = imageReceiver.z();
        ff8Var.f = this.c;
        ff8Var.j = 0;
        ff8Var.i = 0;
        return ff8Var;
    }
}
