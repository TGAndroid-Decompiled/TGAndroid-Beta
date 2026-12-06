package defpackage;

import java.util.HashMap;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class v68 extends qj8 {
    public final r78 a;

    public v68(r78 r78Var) {
        this.a = r78Var;
    }

    @Override
    public final void A(int i) {
        r5a r5aVar;
        r78 r78Var = this.a;
        byte b = r78Var.T0;
        if (b == 1) {
            r5aVar = r78Var.k1;
        } else if (b == 4) {
            r5aVar = (r5a) r78Var.l1.get(i);
        } else if (b == 2) {
            r5aVar = r78Var.m1;
        } else if (b == 3) {
            r5aVar = r78Var.n1;
        } else {
            r5aVar = (r5a) r78Var.j1.get(i);
        }
        p78 p78Var = (p78) r78Var.o1.remove(r5aVar);
        if (p78Var == null) {
            return;
        }
        String g1 = r78.g1(r5aVar);
        byte b2 = r78Var.T0;
        String str = null;
        if (b2 == 1) {
            r78Var.k1 = null;
            str = f10.i("selfie", g1);
        } else if (b2 == 4) {
            str = f10.i("translation", g1);
        } else if (b2 == 2) {
            r78Var.m1 = null;
            str = f10.i("front", g1);
        } else if (b2 == 3) {
            r78Var.n1 = null;
            str = f10.i("reverse", g1);
        } else if (b2 == 0) {
            str = f10.i("files", g1);
        }
        if (str != null) {
            HashMap hashMap = r78Var.y1;
            if (hashMap != null) {
                hashMap.remove(str);
            }
            HashMap hashMap2 = r78Var.z1;
            if (hashMap2 != null) {
                hashMap2.remove(str);
            }
        }
        r78Var.W1(r78Var.T0);
        r78Var.j0.removeView(p78Var);
    }

    @Override
    public final xj8 M(k97 k97Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        if (i >= 0) {
            r78 r78Var = this.a;
            if (i < r78Var.j0.getChildCount()) {
                p78 p78Var = (p78) r78Var.j0.getChildAt(i);
                int[] iArr = new int[2];
                p78Var.c.getLocationInWindow(iArr);
                xj8 xj8Var = new xj8();
                xj8Var.b = iArr[0];
                xj8Var.c = iArr[1];
                xj8Var.d = r78Var.j0;
                ImageReceiver imageReceiver = p78Var.c.getImageReceiver();
                xj8Var.a = imageReceiver;
                xj8Var.e = imageReceiver.p();
                return xj8Var;
            }
            return null;
        }
        return null;
    }

    @Override
    public final String c0() {
        if (this.a.T0 == 1) {
            return fg6.a0("PassportDeleteSelfieAlert", null, 2131747256, new Object[0]);
        }
        return fg6.a0("PassportDeleteScanAlert", null, 2131747258, new Object[0]);
    }
}
