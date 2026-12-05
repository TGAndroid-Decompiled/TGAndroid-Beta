package defpackage;

import java.util.HashMap;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class o68 extends ij8 {
    public final k78 a;

    public o68(k78 k78Var) {
        this.a = k78Var;
    }

    @Override
    public final void A(int i) {
        h5a h5aVar;
        k78 k78Var = this.a;
        byte b = k78Var.T0;
        if (b == 1) {
            h5aVar = k78Var.k1;
        } else if (b == 4) {
            h5aVar = (h5a) k78Var.l1.get(i);
        } else if (b == 2) {
            h5aVar = k78Var.m1;
        } else if (b == 3) {
            h5aVar = k78Var.n1;
        } else {
            h5aVar = (h5a) k78Var.j1.get(i);
        }
        i78 i78Var = (i78) k78Var.o1.remove(h5aVar);
        if (i78Var == null) {
            return;
        }
        String g1 = k78.g1(h5aVar);
        byte b2 = k78Var.T0;
        String str = null;
        if (b2 == 1) {
            k78Var.k1 = null;
            str = a10.i("selfie", g1);
        } else if (b2 == 4) {
            str = a10.i("translation", g1);
        } else if (b2 == 2) {
            k78Var.m1 = null;
            str = a10.i("front", g1);
        } else if (b2 == 3) {
            k78Var.n1 = null;
            str = a10.i("reverse", g1);
        } else if (b2 == 0) {
            str = a10.i("files", g1);
        }
        if (str != null) {
            HashMap hashMap = k78Var.y1;
            if (hashMap != null) {
                hashMap.remove(str);
            }
            HashMap hashMap2 = k78Var.z1;
            if (hashMap2 != null) {
                hashMap2.remove(str);
            }
        }
        k78Var.W1(k78Var.T0);
        k78Var.j0.removeView(i78Var);
    }

    @Override
    public final pj8 M(e97 e97Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        if (i >= 0) {
            k78 k78Var = this.a;
            if (i < k78Var.j0.getChildCount()) {
                i78 i78Var = (i78) k78Var.j0.getChildAt(i);
                int[] iArr = new int[2];
                i78Var.c.getLocationInWindow(iArr);
                pj8 pj8Var = new pj8();
                pj8Var.b = iArr[0];
                pj8Var.c = iArr[1];
                pj8Var.d = k78Var.j0;
                ImageReceiver imageReceiver = i78Var.c.getImageReceiver();
                pj8Var.a = imageReceiver;
                pj8Var.e = imageReceiver.p();
                return pj8Var;
            }
            return null;
        }
        return null;
    }

    @Override
    public final String c0() {
        if (this.a.T0 == 1) {
            return ag6.a0("PassportDeleteSelfieAlert", null, 2131747255, new Object[0]);
        }
        return ag6.a0("PassportDeleteScanAlert", null, 2131747257, new Object[0]);
    }
}
