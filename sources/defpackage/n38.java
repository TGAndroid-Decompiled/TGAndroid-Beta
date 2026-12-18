package defpackage;

import android.util.SparseArray;
import java.util.ArrayList;
public final class n38 implements Runnable {
    public final byte a;
    public final t38 b;
    public final int c;

    public n38(t38 t38Var, int i, byte b) {
        this.a = b;
        this.b = t38Var;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        t38 t38Var = this.b;
        switch (b) {
            case 0:
                t38Var.getClass();
                v18.e().k(289, Integer.valueOf(t38Var.currentAccount));
                t38Var.getNotificationCenter().k(150, Integer.valueOf(i));
                return;
            case 1:
                v18.e().k(289, Integer.valueOf(t38Var.currentAccount));
                t38Var.getNotificationCenter().k(150, Integer.valueOf(i));
                return;
            case 2:
                v18.e().k(289, Integer.valueOf(t38Var.currentAccount));
                t38Var.getNotificationCenter().k(150, Integer.valueOf(i));
                return;
            case 3:
                v18.e().k(289, Integer.valueOf(t38Var.currentAccount));
                t38Var.getNotificationCenter().k(150, Integer.valueOf(i));
                return;
            case 4:
                if (t38Var.M == 0) {
                    t38Var.w.clear();
                    v18.e().k(260, new Object[0]);
                }
                v18.e().k(289, Integer.valueOf(t38Var.currentAccount));
                t38Var.getNotificationCenter().k(150, Integer.valueOf(i));
                return;
            case 5:
                cu6 cu6Var = t38Var.c;
                ArrayList arrayList = t38Var.a;
                int i2 = 0;
                boolean z = false;
                while (i2 < arrayList.size()) {
                    ug7 ug7Var = (ug7) arrayList.get(i2);
                    if (ug7Var.J && Math.abs(ug7Var.f1()) == i) {
                        arrayList.remove(i2);
                        SparseArray sparseArray = (SparseArray) cu6Var.f(ug7.B0(ug7Var.k));
                        if (sparseArray != null) {
                            sparseArray.remove(ug7Var.f1());
                            if (sparseArray.size() <= 0) {
                                cu6Var.l(ug7.B0(ug7Var.k));
                            }
                        }
                        ArrayList arrayList2 = new ArrayList();
                        arrayList2.add(Integer.valueOf(ug7Var.f1()));
                        t38Var.getMessagesStorage().F(arrayList2, ug7.B0(ug7Var.k));
                        i2--;
                        z = true;
                    }
                    i2++;
                }
                if (z) {
                    t38Var.Z(false);
                    return;
                }
                return;
            case 6:
                t38Var.getClass();
                cu6 cu6Var2 = new cu6();
                cu6Var2.k(0L, pef.a(Integer.valueOf(i)));
                t38Var.M(cu6Var2, false);
                return;
            case 7:
                if (g31.a) {
                    pj4.b("set last online from other device = " + i);
                }
                t38Var.P = i;
                return;
            default:
                t38Var.h(i);
                return;
        }
    }
}
