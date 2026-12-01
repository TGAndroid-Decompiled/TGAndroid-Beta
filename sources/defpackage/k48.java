package defpackage;

import java.util.HashMap;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class k48 extends hh8 {
    public final h58 a;

    public k48(h58 h58Var) {
        this.a = h58Var;
    }

    @Override
    public final void A(int i) {
        f3a f3aVar;
        h58 h58Var = this.a;
        byte b = h58Var.T0;
        if (b == 1) {
            f3aVar = h58Var.k1;
        } else if (b == 4) {
            f3aVar = (f3a) h58Var.l1.get(i);
        } else if (b == 2) {
            f3aVar = h58Var.m1;
        } else if (b == 3) {
            f3aVar = h58Var.n1;
        } else {
            f3aVar = (f3a) h58Var.j1.get(i);
        }
        f58 f58Var = (f58) h58Var.o1.remove(f3aVar);
        if (f58Var == null) {
            return;
        }
        String f1 = h58.f1(f3aVar);
        byte b2 = h58Var.T0;
        String str = null;
        if (b2 == 1) {
            h58Var.k1 = null;
            str = m00.i("selfie", f1);
        } else if (b2 == 4) {
            str = m00.i("translation", f1);
        } else if (b2 == 2) {
            h58Var.m1 = null;
            str = m00.i("front", f1);
        } else if (b2 == 3) {
            h58Var.n1 = null;
            str = m00.i("reverse", f1);
        } else if (b2 == 0) {
            str = m00.i("files", f1);
        }
        if (str != null) {
            HashMap hashMap = h58Var.y1;
            if (hashMap != null) {
                hashMap.remove(str);
            }
            HashMap hashMap2 = h58Var.z1;
            if (hashMap2 != null) {
                hashMap2.remove(str);
            }
        }
        h58Var.V1(h58Var.T0);
        h58Var.j0.removeView(f58Var);
    }

    @Override
    public final oh8 M(z77 z77Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        if (i >= 0) {
            h58 h58Var = this.a;
            if (i < h58Var.j0.getChildCount()) {
                f58 f58Var = (f58) h58Var.j0.getChildAt(i);
                int[] iArr = new int[2];
                f58Var.c.getLocationInWindow(iArr);
                oh8 oh8Var = new oh8();
                oh8Var.b = iArr[0];
                oh8Var.c = iArr[1];
                oh8Var.d = h58Var.j0;
                ImageReceiver imageReceiver = f58Var.c.getImageReceiver();
                oh8Var.a = imageReceiver;
                oh8Var.e = imageReceiver.p();
                return oh8Var;
            }
            return null;
        }
        return null;
    }

    @Override
    public final String c0() {
        if (this.a.T0 == 1) {
            return ue6.a0("PassportDeleteSelfieAlert", null, 2131747300, new Object[0]);
        }
        return ue6.a0("PassportDeleteScanAlert", null, 2131747302, new Object[0]);
    }
}
