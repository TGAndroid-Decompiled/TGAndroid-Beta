package defpackage;

import java.util.HashMap;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class ra8 extends zm8 {
    public final mb8 a;

    public ra8(mb8 mb8Var) {
        this.a = mb8Var;
    }

    @Override
    public final void A(int i) {
        n8a n8aVar;
        mb8 mb8Var = this.a;
        byte b = mb8Var.W0;
        if (b == 1) {
            n8aVar = mb8Var.n1;
        } else if (b == 4) {
            n8aVar = (n8a) mb8Var.o1.get(i);
        } else if (b == 2) {
            n8aVar = mb8Var.p1;
        } else if (b == 3) {
            n8aVar = mb8Var.q1;
        } else {
            n8aVar = (n8a) mb8Var.m1.get(i);
        }
        kb8 kb8Var = (kb8) mb8Var.r1.remove(n8aVar);
        if (kb8Var == null) {
            return;
        }
        String o1 = mb8.o1(n8aVar);
        byte b2 = mb8Var.W0;
        String str = null;
        if (b2 == 1) {
            mb8Var.n1 = null;
            str = h50.i("selfie", o1);
        } else if (b2 == 4) {
            str = h50.i("translation", o1);
        } else if (b2 == 2) {
            mb8Var.p1 = null;
            str = h50.i("front", o1);
        } else if (b2 == 3) {
            mb8Var.q1 = null;
            str = h50.i("reverse", o1);
        } else if (b2 == 0) {
            str = h50.i("files", o1);
        }
        if (str != null) {
            HashMap hashMap = mb8Var.B1;
            if (hashMap != null) {
                hashMap.remove(str);
            }
            HashMap hashMap2 = mb8Var.C1;
            if (hashMap2 != null) {
                hashMap2.remove(str);
            }
        }
        mb8Var.e2(mb8Var.W0);
        mb8Var.m0.removeView(kb8Var);
    }

    @Override
    public final gn8 M(dc7 dc7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        if (i >= 0) {
            mb8 mb8Var = this.a;
            if (i < mb8Var.m0.getChildCount()) {
                kb8 kb8Var = (kb8) mb8Var.m0.getChildAt(i);
                int[] iArr = new int[2];
                kb8Var.c.getLocationInWindow(iArr);
                gn8 gn8Var = new gn8();
                gn8Var.b = iArr[0];
                gn8Var.c = iArr[1];
                gn8Var.d = mb8Var.m0;
                ImageReceiver imageReceiver = kb8Var.c.getImageReceiver();
                gn8Var.a = imageReceiver;
                gn8Var.e = imageReceiver.o();
                return gn8Var;
            }
            return null;
        }
        return null;
    }

    @Override
    public final String c0() {
        if (this.a.W0 == 1) {
            return fj6.a0("PassportDeleteSelfieAlert", null, 2131747113, new Object[0]);
        }
        return fj6.a0("PassportDeleteScanAlert", null, 2131747115, new Object[0]);
    }
}
