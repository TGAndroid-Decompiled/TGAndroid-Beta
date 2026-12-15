package defpackage;

import java.util.HashMap;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class t88 extends rl8 {
    public final r98 a;

    public t88(r98 r98Var) {
        this.a = r98Var;
    }

    @Override
    public final void A(int i) {
        k7a k7aVar;
        r98 r98Var = this.a;
        byte b = r98Var.T0;
        if (b == 1) {
            k7aVar = r98Var.k1;
        } else if (b == 4) {
            k7aVar = (k7a) r98Var.l1.get(i);
        } else if (b == 2) {
            k7aVar = r98Var.m1;
        } else if (b == 3) {
            k7aVar = r98Var.n1;
        } else {
            k7aVar = (k7a) r98Var.j1.get(i);
        }
        p98 p98Var = (p98) r98Var.o1.remove(k7aVar);
        if (p98Var == null) {
            return;
        }
        String h1 = r98.h1(k7aVar);
        byte b2 = r98Var.T0;
        String str = null;
        if (b2 == 1) {
            r98Var.k1 = null;
            str = o40.j("selfie", h1);
        } else if (b2 == 4) {
            str = o40.j("translation", h1);
        } else if (b2 == 2) {
            r98Var.m1 = null;
            str = o40.j("front", h1);
        } else if (b2 == 3) {
            r98Var.n1 = null;
            str = o40.j("reverse", h1);
        } else if (b2 == 0) {
            str = o40.j("files", h1);
        }
        if (str != null) {
            HashMap hashMap = r98Var.y1;
            if (hashMap != null) {
                hashMap.remove(str);
            }
            HashMap hashMap2 = r98Var.z1;
            if (hashMap2 != null) {
                hashMap2.remove(str);
            }
        }
        r98Var.X1(r98Var.T0);
        r98Var.j0.removeView(p98Var);
    }

    @Override
    public final yl8 M(ab7 ab7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        if (i >= 0) {
            r98 r98Var = this.a;
            if (i < r98Var.j0.getChildCount()) {
                p98 p98Var = (p98) r98Var.j0.getChildAt(i);
                int[] iArr = new int[2];
                p98Var.c.getLocationInWindow(iArr);
                yl8 yl8Var = new yl8();
                yl8Var.b = iArr[0];
                yl8Var.c = iArr[1];
                yl8Var.d = r98Var.j0;
                ImageReceiver imageReceiver = p98Var.c.getImageReceiver();
                yl8Var.a = imageReceiver;
                yl8Var.e = imageReceiver.p();
                return yl8Var;
            }
            return null;
        }
        return null;
    }

    @Override
    public final String c0() {
        if (this.a.T0 == 1) {
            return hi6.a0("PassportDeleteSelfieAlert", null, 2131747223, new Object[0]);
        }
        return hi6.a0("PassportDeleteScanAlert", null, 2131747225, new Object[0]);
    }
}
