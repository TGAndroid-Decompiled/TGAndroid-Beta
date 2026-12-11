package defpackage;

import java.util.HashMap;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class p78 extends nk8 {
    public final m88 a;

    public p78(m88 m88Var) {
        this.a = m88Var;
    }

    @Override
    public final void A(int i) {
        d6a d6aVar;
        m88 m88Var = this.a;
        byte b = m88Var.T0;
        if (b == 1) {
            d6aVar = m88Var.k1;
        } else if (b == 4) {
            d6aVar = (d6a) m88Var.l1.get(i);
        } else if (b == 2) {
            d6aVar = m88Var.m1;
        } else if (b == 3) {
            d6aVar = m88Var.n1;
        } else {
            d6aVar = (d6a) m88Var.j1.get(i);
        }
        k88 k88Var = (k88) m88Var.o1.remove(d6aVar);
        if (k88Var == null) {
            return;
        }
        String h1 = m88.h1(d6aVar);
        byte b2 = m88Var.T0;
        String str = null;
        if (b2 == 1) {
            m88Var.k1 = null;
            str = j10.i("selfie", h1);
        } else if (b2 == 4) {
            str = j10.i("translation", h1);
        } else if (b2 == 2) {
            m88Var.m1 = null;
            str = j10.i("front", h1);
        } else if (b2 == 3) {
            m88Var.n1 = null;
            str = j10.i("reverse", h1);
        } else if (b2 == 0) {
            str = j10.i("files", h1);
        }
        if (str != null) {
            HashMap hashMap = m88Var.y1;
            if (hashMap != null) {
                hashMap.remove(str);
            }
            HashMap hashMap2 = m88Var.z1;
            if (hashMap2 != null) {
                hashMap2.remove(str);
            }
        }
        m88Var.X1(m88Var.T0);
        m88Var.j0.removeView(k88Var);
    }

    @Override
    public final vk8 M(ca7 ca7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        if (i >= 0) {
            m88 m88Var = this.a;
            if (i < m88Var.j0.getChildCount()) {
                k88 k88Var = (k88) m88Var.j0.getChildAt(i);
                int[] iArr = new int[2];
                k88Var.c.getLocationInWindow(iArr);
                vk8 vk8Var = new vk8();
                vk8Var.b = iArr[0];
                vk8Var.c = iArr[1];
                vk8Var.d = m88Var.j0;
                ImageReceiver imageReceiver = k88Var.c.getImageReceiver();
                vk8Var.a = imageReceiver;
                vk8Var.e = imageReceiver.p();
                return vk8Var;
            }
            return null;
        }
        return null;
    }

    @Override
    public final String c0() {
        if (this.a.T0 == 1) {
            return jh6.a0("PassportDeleteSelfieAlert", null, 2131747239, new Object[0]);
        }
        return jh6.a0("PassportDeleteScanAlert", null, 2131747241, new Object[0]);
    }
}
