package defpackage;

import android.util.SparseArray;
import java.util.ArrayList;
public final class kx7 implements Runnable {
    public final byte a;
    public final qx7 b;
    public final int c;

    public kx7(qx7 qx7Var, int i, byte b) {
        this.a = b;
        this.b = qx7Var;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        qx7 qx7Var = this.b;
        switch (b) {
            case 0:
                qx7Var.getClass();
                sv7.e().k(289, Integer.valueOf(qx7Var.currentAccount));
                qx7Var.getNotificationCenter().k(150, Integer.valueOf(i));
                return;
            case 1:
                sv7.e().k(289, Integer.valueOf(qx7Var.currentAccount));
                qx7Var.getNotificationCenter().k(150, Integer.valueOf(i));
                return;
            case 2:
                sv7.e().k(289, Integer.valueOf(qx7Var.currentAccount));
                qx7Var.getNotificationCenter().k(150, Integer.valueOf(i));
                return;
            case 3:
                sv7.e().k(289, Integer.valueOf(qx7Var.currentAccount));
                qx7Var.getNotificationCenter().k(150, Integer.valueOf(i));
                return;
            case 4:
                if (qx7Var.J == 0) {
                    qx7Var.w.clear();
                    sv7.e().k(260, new Object[0]);
                }
                sv7.e().k(289, Integer.valueOf(qx7Var.currentAccount));
                qx7Var.getNotificationCenter().k(150, Integer.valueOf(i));
                return;
            case 5:
                uo6 uo6Var = qx7Var.c;
                ArrayList arrayList = qx7Var.a;
                int i2 = 0;
                boolean z = false;
                while (i2 < arrayList.size()) {
                    bb7 bb7Var = (bb7) arrayList.get(i2);
                    if (bb7Var.J && Math.abs(bb7Var.f1()) == i) {
                        arrayList.remove(i2);
                        SparseArray sparseArray = (SparseArray) uo6Var.f(bb7.B0(bb7Var.k));
                        if (sparseArray != null) {
                            sparseArray.remove(bb7Var.f1());
                            if (sparseArray.size() <= 0) {
                                uo6Var.l(bb7.B0(bb7Var.k));
                            }
                        }
                        ArrayList arrayList2 = new ArrayList();
                        arrayList2.add(Integer.valueOf(bb7Var.f1()));
                        qx7Var.getMessagesStorage().F(arrayList2, bb7.B0(bb7Var.k));
                        i2--;
                        z = true;
                    }
                    i2++;
                }
                if (z) {
                    qx7Var.Z(false);
                    return;
                }
                return;
            case 6:
                qx7Var.getClass();
                uo6 uo6Var2 = new uo6();
                uo6Var2.k(0L, a4f.a(Integer.valueOf(i)));
                qx7Var.M(uo6Var2, false);
                return;
            case 7:
                if (o21.a) {
                    cg4.b("set last online from other device = " + i);
                }
                qx7Var.M = i;
                return;
            default:
                qx7Var.h(i);
                return;
        }
    }
}
