package defpackage;

import android.widget.LinearLayout;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class l3b extends lh8 {
    public final ne0 a;
    public final LinearLayout b;
    public final long c;

    public l3b(ne0 ne0Var, LinearLayout linearLayout, long j) {
        this.a = ne0Var;
        this.b = linearLayout;
        this.c = j;
    }

    @Override
    public final boolean K() {
        return true;
    }

    @Override
    public final sh8 M(z77 z77Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        ne0 ne0Var = this.a;
        ImageReceiver imageReceiver = ne0Var.getImageReceiver();
        int[] iArr = new int[2];
        ne0Var.getLocationInWindow(iArr);
        sh8 sh8Var = new sh8();
        sh8Var.b = iArr[0];
        sh8Var.c = iArr[1];
        sh8Var.d = this.b;
        sh8Var.m = null;
        sh8Var.a = imageReceiver;
        if (z) {
            sh8Var.e = imageReceiver.p();
        }
        sh8Var.h = imageReceiver.z();
        sh8Var.f = this.c;
        sh8Var.j = 0;
        sh8Var.i = 0;
        return sh8Var;
    }
}
