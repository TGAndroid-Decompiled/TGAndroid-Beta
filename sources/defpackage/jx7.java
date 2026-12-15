package defpackage;

import android.util.SparseArray;
import java.util.ArrayList;
public final class jx7 implements Runnable {
    public final byte a;
    public final px7 b;
    public final int c;

    public jx7(px7 px7Var, int i, byte b) {
        this.a = b;
        this.b = px7Var;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        px7 px7Var = this.b;
        switch (b) {
            case 0:
                px7Var.getClass();
                rv7.e().k(289, Integer.valueOf(px7Var.currentAccount));
                px7Var.getNotificationCenter().k(150, Integer.valueOf(i));
                return;
            case 1:
                rv7.e().k(289, Integer.valueOf(px7Var.currentAccount));
                px7Var.getNotificationCenter().k(150, Integer.valueOf(i));
                return;
            case 2:
                rv7.e().k(289, Integer.valueOf(px7Var.currentAccount));
                px7Var.getNotificationCenter().k(150, Integer.valueOf(i));
                return;
            case 3:
                rv7.e().k(289, Integer.valueOf(px7Var.currentAccount));
                px7Var.getNotificationCenter().k(150, Integer.valueOf(i));
                return;
            case 4:
                if (px7Var.J == 0) {
                    px7Var.w.clear();
                    rv7.e().k(260, new Object[0]);
                }
                rv7.e().k(289, Integer.valueOf(px7Var.currentAccount));
                px7Var.getNotificationCenter().k(150, Integer.valueOf(i));
                return;
            case 5:
                to6 to6Var = px7Var.c;
                ArrayList arrayList = px7Var.a;
                int i2 = 0;
                boolean z = false;
                while (i2 < arrayList.size()) {
                    ab7 ab7Var = (ab7) arrayList.get(i2);
                    if (ab7Var.J && Math.abs(ab7Var.f1()) == i) {
                        arrayList.remove(i2);
                        SparseArray sparseArray = (SparseArray) to6Var.f(ab7.B0(ab7Var.k));
                        if (sparseArray != null) {
                            sparseArray.remove(ab7Var.f1());
                            if (sparseArray.size() <= 0) {
                                to6Var.l(ab7.B0(ab7Var.k));
                            }
                        }
                        ArrayList arrayList2 = new ArrayList();
                        arrayList2.add(Integer.valueOf(ab7Var.f1()));
                        px7Var.getMessagesStorage().F(arrayList2, ab7.B0(ab7Var.k));
                        i2--;
                        z = true;
                    }
                    i2++;
                }
                if (z) {
                    px7Var.Z(false);
                    return;
                }
                return;
            case 6:
                px7Var.getClass();
                to6 to6Var2 = new to6();
                to6Var2.k(0L, y3f.a(Integer.valueOf(i)));
                px7Var.M(to6Var2, false);
                return;
            case 7:
                if (o21.a) {
                    bg4.b("set last online from other device = " + i);
                }
                px7Var.M = i;
                return;
            default:
                px7Var.h(i);
                return;
        }
    }
}
