package defpackage;

import android.widget.LinearLayout;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class n1b extends ei8 {
    public final wf0 a;
    public final LinearLayout b;
    public final long c;

    public n1b(wf0 wf0Var, LinearLayout linearLayout, long j) {
        this.a = wf0Var;
        this.b = linearLayout;
        this.c = j;
    }

    @Override
    public final boolean K() {
        return true;
    }

    @Override
    public final li8 M(z77 z77Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        wf0 wf0Var = this.a;
        ImageReceiver imageReceiver = wf0Var.getImageReceiver();
        int[] iArr = new int[2];
        wf0Var.getLocationInWindow(iArr);
        li8 li8Var = new li8();
        li8Var.b = iArr[0];
        li8Var.c = iArr[1];
        li8Var.d = this.b;
        li8Var.m = null;
        li8Var.a = imageReceiver;
        if (z) {
            li8Var.e = imageReceiver.o();
        }
        li8Var.h = imageReceiver.y();
        li8Var.f = this.c;
        li8Var.j = 0;
        li8Var.i = 0;
        return li8Var;
    }
}
