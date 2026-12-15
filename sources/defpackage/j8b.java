package defpackage;

import android.widget.LinearLayout;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class j8b extends ul8 {
    public final mf0 a;
    public final LinearLayout b;
    public final long c;

    public j8b(mf0 mf0Var, LinearLayout linearLayout, long j) {
        this.a = mf0Var;
        this.b = linearLayout;
        this.c = j;
    }

    @Override
    public final boolean K() {
        return true;
    }

    @Override
    public final bm8 M(db7 db7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        mf0 mf0Var = this.a;
        ImageReceiver imageReceiver = mf0Var.getImageReceiver();
        int[] iArr = new int[2];
        mf0Var.getLocationInWindow(iArr);
        bm8 bm8Var = new bm8();
        bm8Var.b = iArr[0];
        bm8Var.c = iArr[1];
        bm8Var.d = this.b;
        bm8Var.m = null;
        bm8Var.a = imageReceiver;
        if (z) {
            bm8Var.e = imageReceiver.p();
        }
        bm8Var.h = imageReceiver.z();
        bm8Var.f = this.c;
        bm8Var.j = 0;
        bm8Var.i = 0;
        return bm8Var;
    }
}
