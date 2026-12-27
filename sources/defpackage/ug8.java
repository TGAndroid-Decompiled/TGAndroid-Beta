package defpackage;

import java.util.HashMap;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class ug8 extends st8 {
    public final rh8 a;

    public ug8(rh8 rh8Var) {
        this.a = rh8Var;
    }

    @Override
    public final void A(int i) {
        mga mgaVar;
        rh8 rh8Var = this.a;
        byte b = rh8Var.W0;
        if (b == 1) {
            mgaVar = rh8Var.n1;
        } else if (b == 4) {
            mgaVar = (mga) rh8Var.o1.get(i);
        } else if (b == 2) {
            mgaVar = rh8Var.p1;
        } else if (b == 3) {
            mgaVar = rh8Var.q1;
        } else {
            mgaVar = (mga) rh8Var.m1.get(i);
        }
        ph8 ph8Var = (ph8) rh8Var.r1.remove(mgaVar);
        if (ph8Var == null) {
            return;
        }
        String o1 = rh8.o1(mgaVar);
        byte b2 = rh8Var.W0;
        String str = null;
        if (b2 == 1) {
            rh8Var.n1 = null;
            str = w50.i("selfie", o1);
        } else if (b2 == 4) {
            str = w50.i("translation", o1);
        } else if (b2 == 2) {
            rh8Var.p1 = null;
            str = w50.i("front", o1);
        } else if (b2 == 3) {
            rh8Var.q1 = null;
            str = w50.i("reverse", o1);
        } else if (b2 == 0) {
            str = w50.i("files", o1);
        }
        if (str != null) {
            HashMap hashMap = rh8Var.B1;
            if (hashMap != null) {
                hashMap.remove(str);
            }
            HashMap hashMap2 = rh8Var.C1;
            if (hashMap2 != null) {
                hashMap2.remove(str);
            }
        }
        rh8Var.e2(rh8Var.W0);
        rh8Var.m0.removeView(ph8Var);
    }

    @Override
    public final zt8 M(vh7 vh7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        if (i >= 0) {
            rh8 rh8Var = this.a;
            if (i < rh8Var.m0.getChildCount()) {
                ph8 ph8Var = (ph8) rh8Var.m0.getChildAt(i);
                int[] iArr = new int[2];
                ph8Var.c.getLocationInWindow(iArr);
                zt8 zt8Var = new zt8();
                zt8Var.b = iArr[0];
                zt8Var.c = iArr[1];
                zt8Var.d = rh8Var.m0;
                ImageReceiver imageReceiver = ph8Var.c.getImageReceiver();
                zt8Var.a = imageReceiver;
                zt8Var.e = imageReceiver.o();
                return zt8Var;
            }
            return null;
        }
        return null;
    }

    @Override
    public final String c0() {
        if (this.a.W0 == 1) {
            return qo6.a0("PassportDeleteSelfieAlert", null, 2131747146, new Object[0]);
        }
        return qo6.a0("PassportDeleteScanAlert", null, 2131747148, new Object[0]);
    }
}
