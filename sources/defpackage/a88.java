package defpackage;

import java.util.HashMap;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class a88 extends xk8 {
    public final w88 a;

    public a88(w88 w88Var) {
        this.a = w88Var;
    }

    @Override
    public final void A(int i) {
        l6a l6aVar;
        w88 w88Var = this.a;
        byte b = w88Var.T0;
        if (b == 1) {
            l6aVar = w88Var.k1;
        } else if (b == 4) {
            l6aVar = (l6a) w88Var.l1.get(i);
        } else if (b == 2) {
            l6aVar = w88Var.m1;
        } else if (b == 3) {
            l6aVar = w88Var.n1;
        } else {
            l6aVar = (l6a) w88Var.j1.get(i);
        }
        u88 u88Var = (u88) w88Var.o1.remove(l6aVar);
        if (u88Var == null) {
            return;
        }
        String g1 = w88.g1(l6aVar);
        byte b2 = w88Var.T0;
        String str = null;
        if (b2 == 1) {
            w88Var.k1 = null;
            str = k10.i("selfie", g1);
        } else if (b2 == 4) {
            str = k10.i("translation", g1);
        } else if (b2 == 2) {
            w88Var.m1 = null;
            str = k10.i("front", g1);
        } else if (b2 == 3) {
            w88Var.n1 = null;
            str = k10.i("reverse", g1);
        } else if (b2 == 0) {
            str = k10.i("files", g1);
        }
        if (str != null) {
            HashMap hashMap = w88Var.y1;
            if (hashMap != null) {
                hashMap.remove(str);
            }
            HashMap hashMap2 = w88Var.z1;
            if (hashMap2 != null) {
                hashMap2.remove(str);
            }
        }
        w88Var.W1(w88Var.T0);
        w88Var.j0.removeView(u88Var);
    }

    @Override
    public final el8 M(pa7 pa7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        if (i >= 0) {
            w88 w88Var = this.a;
            if (i < w88Var.j0.getChildCount()) {
                u88 u88Var = (u88) w88Var.j0.getChildAt(i);
                int[] iArr = new int[2];
                u88Var.c.getLocationInWindow(iArr);
                el8 el8Var = new el8();
                el8Var.b = iArr[0];
                el8Var.c = iArr[1];
                el8Var.d = w88Var.j0;
                ImageReceiver imageReceiver = u88Var.c.getImageReceiver();
                el8Var.a = imageReceiver;
                el8Var.e = imageReceiver.p();
                return el8Var;
            }
            return null;
        }
        return null;
    }

    @Override
    public final String c0() {
        if (this.a.T0 == 1) {
            return kh6.a0("PassportDeleteSelfieAlert", null, 2131747247, new Object[0]);
        }
        return kh6.a0("PassportDeleteScanAlert", null, 2131747249, new Object[0]);
    }
}
