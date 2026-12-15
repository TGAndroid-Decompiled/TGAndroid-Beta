package defpackage;

import android.util.SparseArray;
import java.util.ArrayList;
public final class gx7 implements Runnable {
    public final byte a;
    public final mx7 b;
    public final int c;

    public gx7(mx7 mx7Var, int i, byte b) {
        this.a = b;
        this.b = mx7Var;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        mx7 mx7Var = this.b;
        switch (b) {
            case 0:
                mx7Var.getClass();
                ov7.e().k(289, Integer.valueOf(mx7Var.currentAccount));
                mx7Var.getNotificationCenter().k(150, Integer.valueOf(i));
                return;
            case 1:
                ov7.e().k(289, Integer.valueOf(mx7Var.currentAccount));
                mx7Var.getNotificationCenter().k(150, Integer.valueOf(i));
                return;
            case 2:
                ov7.e().k(289, Integer.valueOf(mx7Var.currentAccount));
                mx7Var.getNotificationCenter().k(150, Integer.valueOf(i));
                return;
            case 3:
                ov7.e().k(289, Integer.valueOf(mx7Var.currentAccount));
                mx7Var.getNotificationCenter().k(150, Integer.valueOf(i));
                return;
            case 4:
                if (mx7Var.J == 0) {
                    mx7Var.w.clear();
                    ov7.e().k(260, new Object[0]);
                }
                ov7.e().k(289, Integer.valueOf(mx7Var.currentAccount));
                mx7Var.getNotificationCenter().k(150, Integer.valueOf(i));
                return;
            case 5:
                ro6 ro6Var = mx7Var.c;
                ArrayList arrayList = mx7Var.a;
                int i2 = 0;
                boolean z = false;
                while (i2 < arrayList.size()) {
                    xa7 xa7Var = (xa7) arrayList.get(i2);
                    if (xa7Var.J && Math.abs(xa7Var.f1()) == i) {
                        arrayList.remove(i2);
                        SparseArray sparseArray = (SparseArray) ro6Var.f(xa7.B0(xa7Var.k));
                        if (sparseArray != null) {
                            sparseArray.remove(xa7Var.f1());
                            if (sparseArray.size() <= 0) {
                                ro6Var.l(xa7.B0(xa7Var.k));
                            }
                        }
                        ArrayList arrayList2 = new ArrayList();
                        arrayList2.add(Integer.valueOf(xa7Var.f1()));
                        mx7Var.getMessagesStorage().F(arrayList2, xa7.B0(xa7Var.k));
                        i2--;
                        z = true;
                    }
                    i2++;
                }
                if (z) {
                    mx7Var.Z(false);
                    return;
                }
                return;
            case 6:
                mx7Var.getClass();
                ro6 ro6Var2 = new ro6();
                ro6Var2.k(0L, o3f.a(Integer.valueOf(i)));
                mx7Var.M(ro6Var2, false);
                return;
            case 7:
                if (o21.a) {
                    zf4.b("set last online from other device = " + i);
                }
                mx7Var.M = i;
                return;
            default:
                mx7Var.h(i);
                return;
        }
    }
}
