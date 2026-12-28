package defpackage;

import android.util.SparseArray;
import java.util.ArrayList;
public final class rx7 implements Runnable {
    public final byte a;
    public final xx7 b;
    public final int c;

    public rx7(xx7 xx7Var, int i, byte b) {
        this.a = b;
        this.b = xx7Var;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        xx7 xx7Var = this.b;
        switch (b) {
            case 0:
                xx7Var.getClass();
                yv7.e().k(293, Integer.valueOf(xx7Var.currentAccount));
                xx7Var.getNotificationCenter().k(150, Integer.valueOf(i));
                return;
            case 1:
                yv7.e().k(293, Integer.valueOf(xx7Var.currentAccount));
                xx7Var.getNotificationCenter().k(150, Integer.valueOf(i));
                return;
            case 2:
                yv7.e().k(293, Integer.valueOf(xx7Var.currentAccount));
                xx7Var.getNotificationCenter().k(150, Integer.valueOf(i));
                return;
            case 3:
                yv7.e().k(293, Integer.valueOf(xx7Var.currentAccount));
                xx7Var.getNotificationCenter().k(150, Integer.valueOf(i));
                return;
            case 4:
                if (xx7Var.M == 0) {
                    xx7Var.w.clear();
                    yv7.e().k(264, new Object[0]);
                }
                yv7.e().k(293, Integer.valueOf(xx7Var.currentAccount));
                xx7Var.getNotificationCenter().k(150, Integer.valueOf(i));
                return;
            case 5:
                xo6 xo6Var = xx7Var.c;
                ArrayList arrayList = xx7Var.a;
                int i2 = 0;
                boolean z = false;
                while (i2 < arrayList.size()) {
                    xa7 xa7Var = (xa7) arrayList.get(i2);
                    if (xa7Var.J && Math.abs(xa7Var.j1()) == i) {
                        arrayList.remove(i2);
                        SparseArray sparseArray = (SparseArray) xo6Var.f(xa7.E0(xa7Var.k));
                        if (sparseArray != null) {
                            sparseArray.remove(xa7Var.j1());
                            if (sparseArray.size() <= 0) {
                                xo6Var.l(xa7.E0(xa7Var.k));
                            }
                        }
                        ArrayList arrayList2 = new ArrayList();
                        arrayList2.add(Integer.valueOf(xa7Var.j1()));
                        xx7Var.getMessagesStorage().G(arrayList2, xa7.E0(xa7Var.k));
                        i2--;
                        z = true;
                    }
                    i2++;
                }
                if (z) {
                    xx7Var.Z(false);
                    return;
                }
                return;
            case 6:
                xx7Var.getClass();
                xo6 xo6Var2 = new xo6();
                xo6Var2.k(0L, zqh.a(Integer.valueOf(i)));
                xx7Var.M(xo6Var2, false);
                return;
            case 7:
                if (y21.a) {
                    tg4.b("set last online from other device = " + i);
                }
                xx7Var.P = i;
                return;
            default:
                xx7Var.h(i);
                return;
        }
    }
}
