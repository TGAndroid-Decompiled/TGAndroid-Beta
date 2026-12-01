package defpackage;

import android.util.SparseArray;
import java.util.ArrayList;
public final class it7 implements Runnable {
    public final byte a;
    public final pt7 b;
    public final int c;

    public it7(pt7 pt7Var, int i, byte b) {
        this.a = b;
        this.b = pt7Var;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        pt7 pt7Var = this.b;
        switch (b) {
            case 0:
                pt7Var.getClass();
                or7.e().k(287, Integer.valueOf(pt7Var.currentAccount));
                pt7Var.getNotificationCenter().k(148, Integer.valueOf(i));
                return;
            case 1:
                or7.e().k(287, Integer.valueOf(pt7Var.currentAccount));
                pt7Var.getNotificationCenter().k(148, Integer.valueOf(i));
                return;
            case 2:
                or7.e().k(287, Integer.valueOf(pt7Var.currentAccount));
                pt7Var.getNotificationCenter().k(148, Integer.valueOf(i));
                return;
            case 3:
                or7.e().k(287, Integer.valueOf(pt7Var.currentAccount));
                pt7Var.getNotificationCenter().k(148, Integer.valueOf(i));
                return;
            case 4:
                if (pt7Var.J == 0) {
                    pt7Var.w.clear();
                    or7.e().k(258, new Object[0]);
                }
                or7.e().k(287, Integer.valueOf(pt7Var.currentAccount));
                pt7Var.getNotificationCenter().k(148, Integer.valueOf(i));
                return;
            case 5:
                fl6 fl6Var = pt7Var.c;
                ArrayList arrayList = pt7Var.a;
                int i2 = 0;
                boolean z = false;
                while (i2 < arrayList.size()) {
                    z77 z77Var = (z77) arrayList.get(i2);
                    if (z77Var.J && Math.abs(z77Var.e1()) == i) {
                        arrayList.remove(i2);
                        SparseArray sparseArray = (SparseArray) fl6Var.f(z77.B0(z77Var.k));
                        if (sparseArray != null) {
                            sparseArray.remove(z77Var.e1());
                            if (sparseArray.size() <= 0) {
                                fl6Var.l(z77.B0(z77Var.k));
                            }
                        }
                        ArrayList arrayList2 = new ArrayList();
                        arrayList2.add(Integer.valueOf(z77Var.e1()));
                        pt7Var.getMessagesStorage().F(arrayList2, z77.B0(z77Var.k));
                        i2--;
                        z = true;
                    }
                    i2++;
                }
                if (z) {
                    pt7Var.Z(false);
                    return;
                }
                return;
            case 6:
                pt7Var.getClass();
                fl6 fl6Var2 = new fl6();
                fl6Var2.k(0L, mye.a(Integer.valueOf(i)));
                pt7Var.M(fl6Var2, false);
                return;
            case 7:
                if (r11.a) {
                    zd4.b("set last online from other device = " + i);
                }
                pt7Var.M = i;
                return;
            default:
                pt7Var.h(i);
                return;
        }
    }
}
