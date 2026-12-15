package defpackage;

import android.widget.LinearLayout;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class c8b extends ol8 {
    public final mf0 a;
    public final LinearLayout b;
    public final long c;

    public c8b(mf0 mf0Var, LinearLayout linearLayout, long j) {
        this.a = mf0Var;
        this.b = linearLayout;
        this.c = j;
    }

    @Override
    public final boolean K() {
        return true;
    }

    @Override
    public final vl8 M(xa7 xa7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        mf0 mf0Var = this.a;
        ImageReceiver imageReceiver = mf0Var.getImageReceiver();
        int[] iArr = new int[2];
        mf0Var.getLocationInWindow(iArr);
        vl8 vl8Var = new vl8();
        vl8Var.b = iArr[0];
        vl8Var.c = iArr[1];
        vl8Var.d = this.b;
        vl8Var.m = null;
        vl8Var.a = imageReceiver;
        if (z) {
            vl8Var.e = imageReceiver.p();
        }
        vl8Var.h = imageReceiver.z();
        vl8Var.f = this.c;
        vl8Var.j = 0;
        vl8Var.i = 0;
        return vl8Var;
    }
}
