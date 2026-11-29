package defpackage;

import java.util.HashMap;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class n28 extends if8 {
    public final j38 a;

    public n28(j38 j38Var) {
        this.a = j38Var;
    }

    @Override
    public final void A(int i) {
        h1a h1aVar;
        j38 j38Var = this.a;
        byte b = j38Var.T0;
        if (b == 1) {
            h1aVar = j38Var.k1;
        } else if (b == 4) {
            h1aVar = (h1a) j38Var.l1.get(i);
        } else if (b == 2) {
            h1aVar = j38Var.m1;
        } else if (b == 3) {
            h1aVar = j38Var.n1;
        } else {
            h1aVar = (h1a) j38Var.j1.get(i);
        }
        h38 h38Var = (h38) j38Var.o1.remove(h1aVar);
        if (h38Var == null) {
            return;
        }
        String g1 = j38.g1(h1aVar);
        byte b2 = j38Var.T0;
        String str = null;
        if (b2 == 1) {
            j38Var.k1 = null;
            str = b10.i("selfie", g1);
        } else if (b2 == 4) {
            str = b10.i("translation", g1);
        } else if (b2 == 2) {
            j38Var.m1 = null;
            str = b10.i("front", g1);
        } else if (b2 == 3) {
            j38Var.n1 = null;
            str = b10.i("reverse", g1);
        } else if (b2 == 0) {
            str = b10.i("files", g1);
        }
        if (str != null) {
            HashMap hashMap = j38Var.y1;
            if (hashMap != null) {
                hashMap.remove(str);
            }
            HashMap hashMap2 = j38Var.z1;
            if (hashMap2 != null) {
                hashMap2.remove(str);
            }
        }
        j38Var.W1(j38Var.T0);
        j38Var.j0.removeView(h38Var);
    }

    @Override
    public final pf8 M(s67 s67Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        if (i >= 0) {
            j38 j38Var = this.a;
            if (i < j38Var.j0.getChildCount()) {
                h38 h38Var = (h38) j38Var.j0.getChildAt(i);
                int[] iArr = new int[2];
                h38Var.c.getLocationInWindow(iArr);
                pf8 pf8Var = new pf8();
                pf8Var.b = iArr[0];
                pf8Var.c = iArr[1];
                pf8Var.d = j38Var.j0;
                ImageReceiver imageReceiver = h38Var.c.getImageReceiver();
                pf8Var.a = imageReceiver;
                pf8Var.e = imageReceiver.p();
                return pf8Var;
            }
            return null;
        }
        return null;
    }

    @Override
    public final String c0() {
        if (this.a.T0 == 1) {
            return nd6.a0("PassportDeleteSelfieAlert", null, 2131747276, new Object[0]);
        }
        return nd6.a0("PassportDeleteScanAlert", null, 2131747278, new Object[0]);
    }
}
