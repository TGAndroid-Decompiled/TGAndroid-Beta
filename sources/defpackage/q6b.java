package defpackage;

import android.widget.LinearLayout;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class q6b extends nk8 {
    public final lf0 a;
    public final LinearLayout b;
    public final long c;

    public q6b(lf0 lf0Var, LinearLayout linearLayout, long j) {
        this.a = lf0Var;
        this.b = linearLayout;
        this.c = j;
    }

    @Override
    public final boolean K() {
        return true;
    }

    @Override
    public final vk8 M(ca7 ca7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        lf0 lf0Var = this.a;
        ImageReceiver imageReceiver = lf0Var.getImageReceiver();
        int[] iArr = new int[2];
        lf0Var.getLocationInWindow(iArr);
        vk8 vk8Var = new vk8();
        vk8Var.b = iArr[0];
        vk8Var.c = iArr[1];
        vk8Var.d = this.b;
        vk8Var.m = null;
        vk8Var.a = imageReceiver;
        if (z) {
            vk8Var.e = imageReceiver.p();
        }
        vk8Var.h = imageReceiver.z();
        vk8Var.f = this.c;
        vk8Var.j = 0;
        vk8Var.i = 0;
        return vk8Var;
    }
}
