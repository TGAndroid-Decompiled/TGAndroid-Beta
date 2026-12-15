package defpackage;

import java.util.HashMap;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class q88 extends ol8 {
    public final o98 a;

    public q88(o98 o98Var) {
        this.a = o98Var;
    }

    @Override
    public final void A(int i) {
        h7a h7aVar;
        o98 o98Var = this.a;
        byte b = o98Var.T0;
        if (b == 1) {
            h7aVar = o98Var.k1;
        } else if (b == 4) {
            h7aVar = (h7a) o98Var.l1.get(i);
        } else if (b == 2) {
            h7aVar = o98Var.m1;
        } else if (b == 3) {
            h7aVar = o98Var.n1;
        } else {
            h7aVar = (h7a) o98Var.j1.get(i);
        }
        m98 m98Var = (m98) o98Var.o1.remove(h7aVar);
        if (m98Var == null) {
            return;
        }
        String h1 = o98.h1(h7aVar);
        byte b2 = o98Var.T0;
        String str = null;
        if (b2 == 1) {
            o98Var.k1 = null;
            str = o40.j("selfie", h1);
        } else if (b2 == 4) {
            str = o40.j("translation", h1);
        } else if (b2 == 2) {
            o98Var.m1 = null;
            str = o40.j("front", h1);
        } else if (b2 == 3) {
            o98Var.n1 = null;
            str = o40.j("reverse", h1);
        } else if (b2 == 0) {
            str = o40.j("files", h1);
        }
        if (str != null) {
            HashMap hashMap = o98Var.y1;
            if (hashMap != null) {
                hashMap.remove(str);
            }
            HashMap hashMap2 = o98Var.z1;
            if (hashMap2 != null) {
                hashMap2.remove(str);
            }
        }
        o98Var.X1(o98Var.T0);
        o98Var.j0.removeView(m98Var);
    }

    @Override
    public final vl8 M(xa7 xa7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        if (i >= 0) {
            o98 o98Var = this.a;
            if (i < o98Var.j0.getChildCount()) {
                m98 m98Var = (m98) o98Var.j0.getChildAt(i);
                int[] iArr = new int[2];
                m98Var.c.getLocationInWindow(iArr);
                vl8 vl8Var = new vl8();
                vl8Var.b = iArr[0];
                vl8Var.c = iArr[1];
                vl8Var.d = o98Var.j0;
                ImageReceiver imageReceiver = m98Var.c.getImageReceiver();
                vl8Var.a = imageReceiver;
                vl8Var.e = imageReceiver.p();
                return vl8Var;
            }
            return null;
        }
        return null;
    }

    @Override
    public final String c0() {
        if (this.a.T0 == 1) {
            return fi6.a0("PassportDeleteSelfieAlert", null, 2131747223, new Object[0]);
        }
        return fi6.a0("PassportDeleteScanAlert", null, 2131747225, new Object[0]);
    }
}
