package defpackage;

import android.util.SparseArray;
import java.util.ArrayList;
public final class qv7 implements Runnable {
    public final byte a;
    public final xv7 b;
    public final int c;

    public qv7(xv7 xv7Var, int i, byte b) {
        this.a = b;
        this.b = xv7Var;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        xv7 xv7Var = this.b;
        switch (b) {
            case 0:
                xv7Var.getClass();
                yt7.e().k(289, Integer.valueOf(xv7Var.currentAccount));
                xv7Var.getNotificationCenter().k(150, Integer.valueOf(i));
                return;
            case 1:
                yt7.e().k(289, Integer.valueOf(xv7Var.currentAccount));
                xv7Var.getNotificationCenter().k(150, Integer.valueOf(i));
                return;
            case 2:
                yt7.e().k(289, Integer.valueOf(xv7Var.currentAccount));
                xv7Var.getNotificationCenter().k(150, Integer.valueOf(i));
                return;
            case 3:
                yt7.e().k(289, Integer.valueOf(xv7Var.currentAccount));
                xv7Var.getNotificationCenter().k(150, Integer.valueOf(i));
                return;
            case 4:
                if (xv7Var.J == 0) {
                    xv7Var.w.clear();
                    yt7.e().k(260, new Object[0]);
                }
                yt7.e().k(289, Integer.valueOf(xv7Var.currentAccount));
                xv7Var.getNotificationCenter().k(150, Integer.valueOf(i));
                return;
            case 5:
                qm6 qm6Var = xv7Var.c;
                ArrayList arrayList = xv7Var.a;
                int i2 = 0;
                boolean z = false;
                while (i2 < arrayList.size()) {
                    k97 k97Var = (k97) arrayList.get(i2);
                    if (k97Var.J && Math.abs(k97Var.f1()) == i) {
                        arrayList.remove(i2);
                        SparseArray sparseArray = (SparseArray) qm6Var.f(k97.B0(k97Var.k));
                        if (sparseArray != null) {
                            sparseArray.remove(k97Var.f1());
                            if (sparseArray.size() <= 0) {
                                qm6Var.l(k97.B0(k97Var.k));
                            }
                        }
                        ArrayList arrayList2 = new ArrayList();
                        arrayList2.add(Integer.valueOf(k97Var.f1()));
                        xv7Var.getMessagesStorage().F(arrayList2, k97.B0(k97Var.k));
                        i2--;
                        z = true;
                    }
                    i2++;
                }
                if (z) {
                    xv7Var.Z(false);
                    return;
                }
                return;
            case 6:
                xv7Var.getClass();
                qm6 qm6Var2 = new qm6();
                qm6Var2.k(0L, e1f.a(Integer.valueOf(i)));
                xv7Var.M(qm6Var2, false);
                return;
            case 7:
                if (j21.a) {
                    if4.b("set last online from other device = " + i);
                }
                xv7Var.M = i;
                return;
            default:
                xv7Var.h(i);
                return;
        }
    }
}
