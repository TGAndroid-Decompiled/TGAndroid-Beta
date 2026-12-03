package defpackage;

import android.widget.LinearLayout;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class e4b extends bi8 {
    public final bf0 a;
    public final LinearLayout b;
    public final long c;

    public e4b(bf0 bf0Var, LinearLayout linearLayout, long j) {
        this.a = bf0Var;
        this.b = linearLayout;
        this.c = j;
    }

    @Override
    public final boolean K() {
        return true;
    }

    @Override
    public final ii8 M(u87 u87Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        bf0 bf0Var = this.a;
        ImageReceiver imageReceiver = bf0Var.getImageReceiver();
        int[] iArr = new int[2];
        bf0Var.getLocationInWindow(iArr);
        ii8 ii8Var = new ii8();
        ii8Var.b = iArr[0];
        ii8Var.c = iArr[1];
        ii8Var.d = this.b;
        ii8Var.m = null;
        ii8Var.a = imageReceiver;
        if (z) {
            ii8Var.e = imageReceiver.p();
        }
        ii8Var.h = imageReceiver.z();
        ii8Var.f = this.c;
        ii8Var.j = 0;
        ii8Var.i = 0;
        return ii8Var;
    }
}
