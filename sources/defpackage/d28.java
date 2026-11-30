package defpackage;

import java.util.HashMap;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class d28 extends ye8 {
    public final z28 a;

    public d28(z28 z28Var) {
        this.a = z28Var;
    }

    @Override
    public final void A(int i) {
        z0a z0aVar;
        z28 z28Var = this.a;
        byte b = z28Var.T0;
        if (b == 1) {
            z0aVar = z28Var.k1;
        } else if (b == 4) {
            z0aVar = (z0a) z28Var.l1.get(i);
        } else if (b == 2) {
            z0aVar = z28Var.m1;
        } else if (b == 3) {
            z0aVar = z28Var.n1;
        } else {
            z0aVar = (z0a) z28Var.j1.get(i);
        }
        x28 x28Var = (x28) z28Var.o1.remove(z0aVar);
        if (x28Var == null) {
            return;
        }
        String f1 = z28.f1(z0aVar);
        byte b2 = z28Var.T0;
        String str = null;
        if (b2 == 1) {
            z28Var.k1 = null;
            str = b00.i("selfie", f1);
        } else if (b2 == 4) {
            str = b00.i("translation", f1);
        } else if (b2 == 2) {
            z28Var.m1 = null;
            str = b00.i("front", f1);
        } else if (b2 == 3) {
            z28Var.n1 = null;
            str = b00.i("reverse", f1);
        } else if (b2 == 0) {
            str = b00.i("files", f1);
        }
        if (str != null) {
            HashMap hashMap = z28Var.y1;
            if (hashMap != null) {
                hashMap.remove(str);
            }
            HashMap hashMap2 = z28Var.z1;
            if (hashMap2 != null) {
                hashMap2.remove(str);
            }
        }
        z28Var.V1(z28Var.T0);
        z28Var.j0.removeView(x28Var);
    }

    @Override
    public final ff8 M(y57 y57Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        if (i >= 0) {
            z28 z28Var = this.a;
            if (i < z28Var.j0.getChildCount()) {
                x28 x28Var = (x28) z28Var.j0.getChildAt(i);
                int[] iArr = new int[2];
                x28Var.c.getLocationInWindow(iArr);
                ff8 ff8Var = new ff8();
                ff8Var.b = iArr[0];
                ff8Var.c = iArr[1];
                ff8Var.d = z28Var.j0;
                ImageReceiver imageReceiver = x28Var.c.getImageReceiver();
                ff8Var.a = imageReceiver;
                ff8Var.e = imageReceiver.p();
                return ff8Var;
            }
            return null;
        }
        return null;
    }

    @Override
    public final String c0() {
        if (this.a.T0 == 1) {
            return sc6.a0("PassportDeleteSelfieAlert", null, 2131747300, new Object[0]);
        }
        return sc6.a0("PassportDeleteScanAlert", null, 2131747302, new Object[0]);
    }
}
