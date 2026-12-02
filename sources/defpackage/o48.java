package defpackage;

import java.util.HashMap;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class o48 extends lh8 {
    public final l58 a;

    public o48(l58 l58Var) {
        this.a = l58Var;
    }

    @Override
    public final void A(int i) {
        j3a j3aVar;
        l58 l58Var = this.a;
        byte b = l58Var.T0;
        if (b == 1) {
            j3aVar = l58Var.k1;
        } else if (b == 4) {
            j3aVar = (j3a) l58Var.l1.get(i);
        } else if (b == 2) {
            j3aVar = l58Var.m1;
        } else if (b == 3) {
            j3aVar = l58Var.n1;
        } else {
            j3aVar = (j3a) l58Var.j1.get(i);
        }
        j58 j58Var = (j58) l58Var.o1.remove(j3aVar);
        if (j58Var == null) {
            return;
        }
        String g1 = l58.g1(j3aVar);
        byte b2 = l58Var.T0;
        String str = null;
        if (b2 == 1) {
            l58Var.k1 = null;
            str = m00.i("selfie", g1);
        } else if (b2 == 4) {
            str = m00.i("translation", g1);
        } else if (b2 == 2) {
            l58Var.m1 = null;
            str = m00.i("front", g1);
        } else if (b2 == 3) {
            l58Var.n1 = null;
            str = m00.i("reverse", g1);
        } else if (b2 == 0) {
            str = m00.i("files", g1);
        }
        if (str != null) {
            HashMap hashMap = l58Var.y1;
            if (hashMap != null) {
                hashMap.remove(str);
            }
            HashMap hashMap2 = l58Var.z1;
            if (hashMap2 != null) {
                hashMap2.remove(str);
            }
        }
        l58Var.W1(l58Var.T0);
        l58Var.j0.removeView(j58Var);
    }

    @Override
    public final sh8 M(z77 z77Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        if (i >= 0) {
            l58 l58Var = this.a;
            if (i < l58Var.j0.getChildCount()) {
                j58 j58Var = (j58) l58Var.j0.getChildAt(i);
                int[] iArr = new int[2];
                j58Var.c.getLocationInWindow(iArr);
                sh8 sh8Var = new sh8();
                sh8Var.b = iArr[0];
                sh8Var.c = iArr[1];
                sh8Var.d = l58Var.j0;
                ImageReceiver imageReceiver = j58Var.c.getImageReceiver();
                sh8Var.a = imageReceiver;
                sh8Var.e = imageReceiver.p();
                return sh8Var;
            }
            return null;
        }
        return null;
    }

    @Override
    public final String c0() {
        if (this.a.T0 == 1) {
            return ue6.a0("PassportDeleteSelfieAlert", null, 2131747295, new Object[0]);
        }
        return ue6.a0("PassportDeleteScanAlert", null, 2131747297, new Object[0]);
    }
}
