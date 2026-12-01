package defpackage;

import java.util.HashMap;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class n48 extends kh8 {
    public final j58 a;

    public n48(j58 j58Var) {
        this.a = j58Var;
    }

    @Override
    public final void A(int i) {
        i3a i3aVar;
        j58 j58Var = this.a;
        byte b = j58Var.T0;
        if (b == 1) {
            i3aVar = j58Var.k1;
        } else if (b == 4) {
            i3aVar = (i3a) j58Var.l1.get(i);
        } else if (b == 2) {
            i3aVar = j58Var.m1;
        } else if (b == 3) {
            i3aVar = j58Var.n1;
        } else {
            i3aVar = (i3a) j58Var.j1.get(i);
        }
        h58 h58Var = (h58) j58Var.o1.remove(i3aVar);
        if (h58Var == null) {
            return;
        }
        String f1 = j58.f1(i3aVar);
        byte b2 = j58Var.T0;
        String str = null;
        if (b2 == 1) {
            j58Var.k1 = null;
            str = m00.i("selfie", f1);
        } else if (b2 == 4) {
            str = m00.i("translation", f1);
        } else if (b2 == 2) {
            j58Var.m1 = null;
            str = m00.i("front", f1);
        } else if (b2 == 3) {
            j58Var.n1 = null;
            str = m00.i("reverse", f1);
        } else if (b2 == 0) {
            str = m00.i("files", f1);
        }
        if (str != null) {
            HashMap hashMap = j58Var.y1;
            if (hashMap != null) {
                hashMap.remove(str);
            }
            HashMap hashMap2 = j58Var.z1;
            if (hashMap2 != null) {
                hashMap2.remove(str);
            }
        }
        j58Var.V1(j58Var.T0);
        j58Var.j0.removeView(h58Var);
    }

    @Override
    public final rh8 M(a87 a87Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        if (i >= 0) {
            j58 j58Var = this.a;
            if (i < j58Var.j0.getChildCount()) {
                h58 h58Var = (h58) j58Var.j0.getChildAt(i);
                int[] iArr = new int[2];
                h58Var.c.getLocationInWindow(iArr);
                rh8 rh8Var = new rh8();
                rh8Var.b = iArr[0];
                rh8Var.c = iArr[1];
                rh8Var.d = j58Var.j0;
                ImageReceiver imageReceiver = h58Var.c.getImageReceiver();
                rh8Var.a = imageReceiver;
                rh8Var.e = imageReceiver.p();
                return rh8Var;
            }
            return null;
        }
        return null;
    }

    @Override
    public final String c0() {
        if (this.a.T0 == 1) {
            return ve6.a0("PassportDeleteSelfieAlert", null, 2131747300, new Object[0]);
        }
        return ve6.a0("PassportDeleteScanAlert", null, 2131747302, new Object[0]);
    }
}
