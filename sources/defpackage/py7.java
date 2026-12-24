package defpackage;

import android.util.SparseArray;
import java.util.ArrayList;
public final class py7 implements Runnable {
    public final byte a;
    public final vy7 b;
    public final int c;

    public py7(vy7 vy7Var, int i, byte b) {
        this.a = b;
        this.b = vy7Var;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        vy7 vy7Var = this.b;
        switch (b) {
            case 0:
                vy7Var.getClass();
                xw7.e().k(292, Integer.valueOf(vy7Var.currentAccount));
                vy7Var.getNotificationCenter().k(150, Integer.valueOf(i));
                return;
            case 1:
                xw7.e().k(292, Integer.valueOf(vy7Var.currentAccount));
                vy7Var.getNotificationCenter().k(150, Integer.valueOf(i));
                return;
            case 2:
                xw7.e().k(292, Integer.valueOf(vy7Var.currentAccount));
                vy7Var.getNotificationCenter().k(150, Integer.valueOf(i));
                return;
            case 3:
                xw7.e().k(292, Integer.valueOf(vy7Var.currentAccount));
                vy7Var.getNotificationCenter().k(150, Integer.valueOf(i));
                return;
            case 4:
                if (vy7Var.J == 0) {
                    vy7Var.w.clear();
                    xw7.e().k(263, new Object[0]);
                }
                xw7.e().k(292, Integer.valueOf(vy7Var.currentAccount));
                vy7Var.getNotificationCenter().k(150, Integer.valueOf(i));
                return;
            case 5:
                kp6 kp6Var = vy7Var.c;
                ArrayList arrayList = vy7Var.a;
                int i2 = 0;
                boolean z = false;
                while (i2 < arrayList.size()) {
                    fc7 fc7Var = (fc7) arrayList.get(i2);
                    if (fc7Var.J && Math.abs(fc7Var.i1()) == i) {
                        arrayList.remove(i2);
                        SparseArray sparseArray = (SparseArray) kp6Var.f(fc7.E0(fc7Var.k));
                        if (sparseArray != null) {
                            sparseArray.remove(fc7Var.i1());
                            if (sparseArray.size() <= 0) {
                                kp6Var.l(fc7.E0(fc7Var.k));
                            }
                        }
                        ArrayList arrayList2 = new ArrayList();
                        arrayList2.add(Integer.valueOf(fc7Var.i1()));
                        vy7Var.getMessagesStorage().F(arrayList2, fc7.E0(fc7Var.k));
                        i2--;
                        z = true;
                    }
                    i2++;
                }
                if (z) {
                    vy7Var.Z(false);
                    return;
                }
                return;
            case 6:
                vy7Var.getClass();
                kp6 kp6Var2 = new kp6();
                kp6Var2.k(0L, f7f.a(Integer.valueOf(i)));
                vy7Var.M(kp6Var2, false);
                return;
            case 7:
                if (l21.a) {
                    zf4.b("set last online from other device = " + i);
                }
                vy7Var.M = i;
                return;
            default:
                vy7Var.h(i);
                return;
        }
    }
}
