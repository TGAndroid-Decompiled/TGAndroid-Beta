package defpackage;

import java.util.HashMap;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class mf8 extends js8 {
    public final lg8 a;

    public mf8(lg8 lg8Var) {
        this.a = lg8Var;
    }

    @Override
    public final void A(int i) {
        dfa dfaVar;
        lg8 lg8Var = this.a;
        byte b = lg8Var.W0;
        if (b == 1) {
            dfaVar = lg8Var.n1;
        } else if (b == 4) {
            dfaVar = (dfa) lg8Var.o1.get(i);
        } else if (b == 2) {
            dfaVar = lg8Var.p1;
        } else if (b == 3) {
            dfaVar = lg8Var.q1;
        } else {
            dfaVar = (dfa) lg8Var.m1.get(i);
        }
        jg8 jg8Var = (jg8) lg8Var.r1.remove(dfaVar);
        if (jg8Var == null) {
            return;
        }
        String o1 = lg8.o1(dfaVar);
        byte b2 = lg8Var.W0;
        String str = null;
        if (b2 == 1) {
            lg8Var.n1 = null;
            str = y40.i("selfie", o1);
        } else if (b2 == 4) {
            str = y40.i("translation", o1);
        } else if (b2 == 2) {
            lg8Var.p1 = null;
            str = y40.i("front", o1);
        } else if (b2 == 3) {
            lg8Var.q1 = null;
            str = y40.i("reverse", o1);
        } else if (b2 == 0) {
            str = y40.i("files", o1);
        }
        if (str != null) {
            HashMap hashMap = lg8Var.B1;
            if (hashMap != null) {
                hashMap.remove(str);
            }
            HashMap hashMap2 = lg8Var.C1;
            if (hashMap2 != null) {
                hashMap2.remove(str);
            }
        }
        lg8Var.e2(lg8Var.W0);
        lg8Var.m0.removeView(jg8Var);
    }

    @Override
    public final qs8 M(ug7 ug7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        if (i >= 0) {
            lg8 lg8Var = this.a;
            if (i < lg8Var.m0.getChildCount()) {
                jg8 jg8Var = (jg8) lg8Var.m0.getChildAt(i);
                int[] iArr = new int[2];
                jg8Var.c.getLocationInWindow(iArr);
                qs8 qs8Var = new qs8();
                qs8Var.b = iArr[0];
                qs8Var.c = iArr[1];
                qs8Var.d = lg8Var.m0;
                ImageReceiver imageReceiver = jg8Var.c.getImageReceiver();
                qs8Var.a = imageReceiver;
                qs8Var.e = imageReceiver.o();
                return qs8Var;
            }
            return null;
        }
        return null;
    }

    @Override
    public final String c0() {
        if (this.a.W0 == 1) {
            return on6.a0("PassportDeleteSelfieAlert", null, 2131747187, new Object[0]);
        }
        return on6.a0("PassportDeleteScanAlert", null, 2131747189, new Object[0]);
    }
}
