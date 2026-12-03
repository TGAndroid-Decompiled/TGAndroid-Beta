package defpackage;

import android.widget.LinearLayout;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class d4b extends ai8 {
    public final af0 a;
    public final LinearLayout b;
    public final long c;

    public d4b(af0 af0Var, LinearLayout linearLayout, long j) {
        this.a = af0Var;
        this.b = linearLayout;
        this.c = j;
    }

    @Override
    public final boolean K() {
        return true;
    }

    @Override
    public final hi8 M(s87 s87Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        af0 af0Var = this.a;
        ImageReceiver imageReceiver = af0Var.getImageReceiver();
        int[] iArr = new int[2];
        af0Var.getLocationInWindow(iArr);
        hi8 hi8Var = new hi8();
        hi8Var.b = iArr[0];
        hi8Var.c = iArr[1];
        hi8Var.d = this.b;
        hi8Var.m = null;
        hi8Var.a = imageReceiver;
        if (z) {
            hi8Var.e = imageReceiver.p();
        }
        hi8Var.h = imageReceiver.z();
        hi8Var.f = this.c;
        hi8Var.j = 0;
        hi8Var.i = 0;
        return hi8Var;
    }
}
