package defpackage;

import android.widget.LinearLayout;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class g8b extends sl8 {
    public final mf0 a;
    public final LinearLayout b;
    public final long c;

    public g8b(mf0 mf0Var, LinearLayout linearLayout, long j) {
        this.a = mf0Var;
        this.b = linearLayout;
        this.c = j;
    }

    @Override
    public final boolean K() {
        return true;
    }

    @Override
    public final zl8 M(bb7 bb7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        mf0 mf0Var = this.a;
        ImageReceiver imageReceiver = mf0Var.getImageReceiver();
        int[] iArr = new int[2];
        mf0Var.getLocationInWindow(iArr);
        zl8 zl8Var = new zl8();
        zl8Var.b = iArr[0];
        zl8Var.c = iArr[1];
        zl8Var.d = this.b;
        zl8Var.m = null;
        zl8Var.a = imageReceiver;
        if (z) {
            zl8Var.e = imageReceiver.p();
        }
        zl8Var.h = imageReceiver.z();
        zl8Var.f = this.c;
        zl8Var.j = 0;
        zl8Var.i = 0;
        return zl8Var;
    }
}
