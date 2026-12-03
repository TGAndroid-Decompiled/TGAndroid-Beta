package defpackage;

import java.util.HashMap;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class e58 extends bi8 {
    public final b68 a;

    public e58(b68 b68Var) {
        this.a = b68Var;
    }

    @Override
    public final void A(int i) {
        z3a z3aVar;
        b68 b68Var = this.a;
        byte b = b68Var.T0;
        if (b == 1) {
            z3aVar = b68Var.k1;
        } else if (b == 4) {
            z3aVar = (z3a) b68Var.l1.get(i);
        } else if (b == 2) {
            z3aVar = b68Var.m1;
        } else if (b == 3) {
            z3aVar = b68Var.n1;
        } else {
            z3aVar = (z3a) b68Var.j1.get(i);
        }
        z58 z58Var = (z58) b68Var.o1.remove(z3aVar);
        if (z58Var == null) {
            return;
        }
        String g1 = b68.g1(z3aVar);
        byte b2 = b68Var.T0;
        String str = null;
        if (b2 == 1) {
            b68Var.k1 = null;
            str = a10.i("selfie", g1);
        } else if (b2 == 4) {
            str = a10.i("translation", g1);
        } else if (b2 == 2) {
            b68Var.m1 = null;
            str = a10.i("front", g1);
        } else if (b2 == 3) {
            b68Var.n1 = null;
            str = a10.i("reverse", g1);
        } else if (b2 == 0) {
            str = a10.i("files", g1);
        }
        if (str != null) {
            HashMap hashMap = b68Var.y1;
            if (hashMap != null) {
                hashMap.remove(str);
            }
            HashMap hashMap2 = b68Var.z1;
            if (hashMap2 != null) {
                hashMap2.remove(str);
            }
        }
        b68Var.W1(b68Var.T0);
        b68Var.j0.removeView(z58Var);
    }

    @Override
    public final ii8 M(u87 u87Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        if (i >= 0) {
            b68 b68Var = this.a;
            if (i < b68Var.j0.getChildCount()) {
                z58 z58Var = (z58) b68Var.j0.getChildAt(i);
                int[] iArr = new int[2];
                z58Var.c.getLocationInWindow(iArr);
                ii8 ii8Var = new ii8();
                ii8Var.b = iArr[0];
                ii8Var.c = iArr[1];
                ii8Var.d = b68Var.j0;
                ImageReceiver imageReceiver = z58Var.c.getImageReceiver();
                ii8Var.a = imageReceiver;
                ii8Var.e = imageReceiver.p();
                return ii8Var;
            }
            return null;
        }
        return null;
    }

    @Override
    public final String c0() {
        if (this.a.T0 == 1) {
            return qf6.a0("PassportDeleteSelfieAlert", null, 2131747295, new Object[0]);
        }
        return qf6.a0("PassportDeleteScanAlert", null, 2131747297, new Object[0]);
    }
}
