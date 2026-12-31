package defpackage;

import android.util.SparseArray;
import java.util.ArrayList;
public final class pu7 implements Runnable {
    public final byte a;
    public final vu7 b;
    public final int c;

    public pu7(vu7 vu7Var, int i, byte b) {
        this.a = b;
        this.b = vu7Var;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        vu7 vu7Var = this.b;
        switch (b) {
            case 0:
                vu7Var.getClass();
                ws7.e().k(293, Integer.valueOf(vu7Var.currentAccount));
                vu7Var.getNotificationCenter().k(150, Integer.valueOf(i));
                return;
            case 1:
                ws7.e().k(293, Integer.valueOf(vu7Var.currentAccount));
                vu7Var.getNotificationCenter().k(150, Integer.valueOf(i));
                return;
            case 2:
                ws7.e().k(293, Integer.valueOf(vu7Var.currentAccount));
                vu7Var.getNotificationCenter().k(150, Integer.valueOf(i));
                return;
            case 3:
                ws7.e().k(293, Integer.valueOf(vu7Var.currentAccount));
                vu7Var.getNotificationCenter().k(150, Integer.valueOf(i));
                return;
            case 4:
                if (vu7Var.M == 0) {
                    vu7Var.w.clear();
                    ws7.e().k(264, new Object[0]);
                }
                ws7.e().k(293, Integer.valueOf(vu7Var.currentAccount));
                vu7Var.getNotificationCenter().k(150, Integer.valueOf(i));
                return;
            case 5:
                bm6 bm6Var = vu7Var.c;
                ArrayList arrayList = vu7Var.a;
                int i2 = 0;
                boolean z = false;
                while (i2 < arrayList.size()) {
                    z77 z77Var = (z77) arrayList.get(i2);
                    if (z77Var.J && Math.abs(z77Var.j1()) == i) {
                        arrayList.remove(i2);
                        SparseArray sparseArray = (SparseArray) bm6Var.f(z77.E0(z77Var.k));
                        if (sparseArray != null) {
                            sparseArray.remove(z77Var.j1());
                            if (sparseArray.size() <= 0) {
                                bm6Var.l(z77.E0(z77Var.k));
                            }
                        }
                        ArrayList arrayList2 = new ArrayList();
                        arrayList2.add(Integer.valueOf(z77Var.j1()));
                        vu7Var.getMessagesStorage().H(arrayList2, z77.E0(z77Var.k));
                        i2--;
                        z = true;
                    }
                    i2++;
                }
                if (z) {
                    vu7Var.c0(false);
                    return;
                }
                return;
            case 6:
                vu7Var.getClass();
                bm6 bm6Var2 = new bm6();
                bm6Var2.k(0L, w2i.a(Integer.valueOf(i)));
                vu7Var.P(bm6Var2, false);
                return;
            case 7:
                if (n21.a) {
                    qe4.b("set last online from other device = " + i);
                }
                vu7Var.P = i;
                return;
            default:
                vu7Var.h(i);
                return;
        }
    }
}
