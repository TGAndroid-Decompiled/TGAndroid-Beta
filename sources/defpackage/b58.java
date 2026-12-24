package defpackage;

import android.util.SparseArray;
import java.util.ArrayList;
public final class b58 implements Runnable {
    public final byte a;
    public final h58 b;
    public final int c;

    public b58(h58 h58Var, int i, byte b) {
        this.a = b;
        this.b = h58Var;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        h58 h58Var = this.b;
        switch (b) {
            case 0:
                h58Var.getClass();
                j38.e().k(293, Integer.valueOf(h58Var.currentAccount));
                h58Var.getNotificationCenter().k(150, Integer.valueOf(i));
                return;
            case 1:
                j38.e().k(293, Integer.valueOf(h58Var.currentAccount));
                h58Var.getNotificationCenter().k(150, Integer.valueOf(i));
                return;
            case 2:
                j38.e().k(293, Integer.valueOf(h58Var.currentAccount));
                h58Var.getNotificationCenter().k(150, Integer.valueOf(i));
                return;
            case 3:
                j38.e().k(293, Integer.valueOf(h58Var.currentAccount));
                h58Var.getNotificationCenter().k(150, Integer.valueOf(i));
                return;
            case 4:
                if (h58Var.M == 0) {
                    h58Var.w.clear();
                    j38.e().k(264, new Object[0]);
                }
                j38.e().k(293, Integer.valueOf(h58Var.currentAccount));
                h58Var.getNotificationCenter().k(150, Integer.valueOf(i));
                return;
            case 5:
                mv6 mv6Var = h58Var.c;
                ArrayList arrayList = h58Var.a;
                int i2 = 0;
                boolean z = false;
                while (i2 < arrayList.size()) {
                    fi7 fi7Var = (fi7) arrayList.get(i2);
                    if (fi7Var.J && Math.abs(fi7Var.i1()) == i) {
                        arrayList.remove(i2);
                        SparseArray sparseArray = (SparseArray) mv6Var.f(fi7.E0(fi7Var.k));
                        if (sparseArray != null) {
                            sparseArray.remove(fi7Var.i1());
                            if (sparseArray.size() <= 0) {
                                mv6Var.l(fi7.E0(fi7Var.k));
                            }
                        }
                        ArrayList arrayList2 = new ArrayList();
                        arrayList2.add(Integer.valueOf(fi7Var.i1()));
                        h58Var.getMessagesStorage().F(arrayList2, fi7.E0(fi7Var.k));
                        i2--;
                        z = true;
                    }
                    i2++;
                }
                if (z) {
                    h58Var.Z(false);
                    return;
                }
                return;
            case 6:
                h58Var.getClass();
                mv6 mv6Var2 = new mv6();
                mv6Var2.k(0L, chf.a(Integer.valueOf(i)));
                h58Var.M(mv6Var2, false);
                return;
            case 7:
                if (g41.a) {
                    tk4.b("set last online from other device = " + i);
                }
                h58Var.P = i;
                return;
            default:
                h58Var.h(i);
                return;
        }
    }
}
