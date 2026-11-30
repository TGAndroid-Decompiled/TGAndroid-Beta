package defpackage;

import android.util.SparseArray;
import java.util.ArrayList;
public final class es7 implements Runnable {
    public final byte a;
    public final ls7 b;
    public final int c;

    public es7(ls7 ls7Var, int i, byte b) {
        this.a = b;
        this.b = ls7Var;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        ls7 ls7Var = this.b;
        switch (b) {
            case 0:
                ls7Var.getClass();
                lq7.e().k(287, Integer.valueOf(ls7Var.currentAccount));
                ls7Var.getNotificationCenter().k(148, Integer.valueOf(i));
                return;
            case 1:
                lq7.e().k(287, Integer.valueOf(ls7Var.currentAccount));
                ls7Var.getNotificationCenter().k(148, Integer.valueOf(i));
                return;
            case 2:
                lq7.e().k(287, Integer.valueOf(ls7Var.currentAccount));
                ls7Var.getNotificationCenter().k(148, Integer.valueOf(i));
                return;
            case 3:
                lq7.e().k(287, Integer.valueOf(ls7Var.currentAccount));
                ls7Var.getNotificationCenter().k(148, Integer.valueOf(i));
                return;
            case 4:
                if (ls7Var.J == 0) {
                    ls7Var.w.clear();
                    lq7.e().k(258, new Object[0]);
                }
                lq7.e().k(287, Integer.valueOf(ls7Var.currentAccount));
                ls7Var.getNotificationCenter().k(148, Integer.valueOf(i));
                return;
            case 5:
                ik6 ik6Var = ls7Var.c;
                ArrayList arrayList = ls7Var.a;
                int i2 = 0;
                boolean z = false;
                while (i2 < arrayList.size()) {
                    a77 a77Var = (a77) arrayList.get(i2);
                    if (a77Var.J && Math.abs(a77Var.e1()) == i) {
                        arrayList.remove(i2);
                        SparseArray sparseArray = (SparseArray) ik6Var.f(a77.B0(a77Var.k));
                        if (sparseArray != null) {
                            sparseArray.remove(a77Var.e1());
                            if (sparseArray.size() <= 0) {
                                ik6Var.l(a77.B0(a77Var.k));
                            }
                        }
                        ArrayList arrayList2 = new ArrayList();
                        arrayList2.add(Integer.valueOf(a77Var.e1()));
                        ls7Var.getMessagesStorage().F(arrayList2, a77.B0(a77Var.k));
                        i2--;
                        z = true;
                    }
                    i2++;
                }
                if (z) {
                    ls7Var.Z(false);
                    return;
                }
                return;
            case 6:
                ls7Var.getClass();
                ik6 ik6Var2 = new ik6();
                ik6Var2.k(0L, gxe.a(Integer.valueOf(i)));
                ls7Var.M(ik6Var2, false);
                return;
            case 7:
                if (g11.a) {
                    ed4.b("set last online from other device = " + i);
                }
                ls7Var.M = i;
                return;
            default:
                ls7Var.h(i);
                return;
        }
    }
}
