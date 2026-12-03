package defpackage;

import java.util.HashMap;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class d58 extends ai8 {
    public final a68 a;

    public d58(a68 a68Var) {
        this.a = a68Var;
    }

    @Override
    public final void A(int i) {
        y3a y3aVar;
        a68 a68Var = this.a;
        byte b = a68Var.T0;
        if (b == 1) {
            y3aVar = a68Var.k1;
        } else if (b == 4) {
            y3aVar = (y3a) a68Var.l1.get(i);
        } else if (b == 2) {
            y3aVar = a68Var.m1;
        } else if (b == 3) {
            y3aVar = a68Var.n1;
        } else {
            y3aVar = (y3a) a68Var.j1.get(i);
        }
        y58 y58Var = (y58) a68Var.o1.remove(y3aVar);
        if (y58Var == null) {
            return;
        }
        String g1 = a68.g1(y3aVar);
        byte b2 = a68Var.T0;
        String str = null;
        if (b2 == 1) {
            a68Var.k1 = null;
            str = z00.i("selfie", g1);
        } else if (b2 == 4) {
            str = z00.i("translation", g1);
        } else if (b2 == 2) {
            a68Var.m1 = null;
            str = z00.i("front", g1);
        } else if (b2 == 3) {
            a68Var.n1 = null;
            str = z00.i("reverse", g1);
        } else if (b2 == 0) {
            str = z00.i("files", g1);
        }
        if (str != null) {
            HashMap hashMap = a68Var.y1;
            if (hashMap != null) {
                hashMap.remove(str);
            }
            HashMap hashMap2 = a68Var.z1;
            if (hashMap2 != null) {
                hashMap2.remove(str);
            }
        }
        a68Var.W1(a68Var.T0);
        a68Var.j0.removeView(y58Var);
    }

    @Override
    public final hi8 M(s87 s87Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        if (i >= 0) {
            a68 a68Var = this.a;
            if (i < a68Var.j0.getChildCount()) {
                y58 y58Var = (y58) a68Var.j0.getChildAt(i);
                int[] iArr = new int[2];
                y58Var.c.getLocationInWindow(iArr);
                hi8 hi8Var = new hi8();
                hi8Var.b = iArr[0];
                hi8Var.c = iArr[1];
                hi8Var.d = a68Var.j0;
                ImageReceiver imageReceiver = y58Var.c.getImageReceiver();
                hi8Var.a = imageReceiver;
                hi8Var.e = imageReceiver.p();
                return hi8Var;
            }
            return null;
        }
        return null;
    }

    @Override
    public final String c0() {
        if (this.a.T0 == 1) {
            return of6.a0("PassportDeleteSelfieAlert", null, 2131747295, new Object[0]);
        }
        return of6.a0("PassportDeleteScanAlert", null, 2131747297, new Object[0]);
    }
}
