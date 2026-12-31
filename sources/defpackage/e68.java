package defpackage;

import java.util.HashMap;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class e68 extends ei8 {
    public final x68 a;

    public e68(x68 x68Var) {
        this.a = x68Var;
    }

    @Override
    public final void A(int i) {
        m2a m2aVar;
        x68 x68Var = this.a;
        byte b = x68Var.W0;
        if (b == 1) {
            m2aVar = x68Var.n1;
        } else if (b == 4) {
            m2aVar = (m2a) x68Var.o1.get(i);
        } else if (b == 2) {
            m2aVar = x68Var.p1;
        } else if (b == 3) {
            m2aVar = x68Var.q1;
        } else {
            m2aVar = (m2a) x68Var.m1.get(i);
        }
        v68 v68Var = (v68) x68Var.r1.remove(m2aVar);
        if (v68Var == null) {
            return;
        }
        String o1 = x68.o1(m2aVar);
        byte b2 = x68Var.W0;
        String str = null;
        if (b2 == 1) {
            x68Var.n1 = null;
            str = c50.i("selfie", o1);
        } else if (b2 == 4) {
            str = c50.i("translation", o1);
        } else if (b2 == 2) {
            x68Var.p1 = null;
            str = c50.i("front", o1);
        } else if (b2 == 3) {
            x68Var.q1 = null;
            str = c50.i("reverse", o1);
        } else if (b2 == 0) {
            str = c50.i("files", o1);
        }
        if (str != null) {
            HashMap hashMap = x68Var.B1;
            if (hashMap != null) {
                hashMap.remove(str);
            }
            HashMap hashMap2 = x68Var.C1;
            if (hashMap2 != null) {
                hashMap2.remove(str);
            }
        }
        x68Var.e2(x68Var.W0);
        x68Var.m0.removeView(v68Var);
    }

    @Override
    public final li8 M(z77 z77Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        if (i >= 0) {
            x68 x68Var = this.a;
            if (i < x68Var.m0.getChildCount()) {
                v68 v68Var = (v68) x68Var.m0.getChildAt(i);
                int[] iArr = new int[2];
                v68Var.c.getLocationInWindow(iArr);
                li8 li8Var = new li8();
                li8Var.b = iArr[0];
                li8Var.c = iArr[1];
                li8Var.d = x68Var.m0;
                ImageReceiver imageReceiver = v68Var.c.getImageReceiver();
                li8Var.a = imageReceiver;
                li8Var.e = imageReceiver.o();
                return li8Var;
            }
            return null;
        }
        return null;
    }

    @Override
    public final String c0() {
        if (this.a.W0 == 1) {
            return rf6.a0("PassportDeleteSelfieAlert", null, 2131747113, new Object[0]);
        }
        return rf6.a0("PassportDeleteScanAlert", null, 2131747115, new Object[0]);
    }
}
