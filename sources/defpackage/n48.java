package defpackage;

import android.util.SparseArray;
import java.util.ArrayList;
public final class n48 implements Runnable {
    public final byte a;
    public final t48 b;
    public final int c;

    public n48(t48 t48Var, int i, byte b) {
        this.a = b;
        this.b = t48Var;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        t48 t48Var = this.b;
        switch (b) {
            case 0:
                t48Var.getClass();
                v28.e().k(293, Integer.valueOf(t48Var.currentAccount));
                t48Var.getNotificationCenter().k(150, Integer.valueOf(i));
                return;
            case 1:
                v28.e().k(293, Integer.valueOf(t48Var.currentAccount));
                t48Var.getNotificationCenter().k(150, Integer.valueOf(i));
                return;
            case 2:
                v28.e().k(293, Integer.valueOf(t48Var.currentAccount));
                t48Var.getNotificationCenter().k(150, Integer.valueOf(i));
                return;
            case 3:
                v28.e().k(293, Integer.valueOf(t48Var.currentAccount));
                t48Var.getNotificationCenter().k(150, Integer.valueOf(i));
                return;
            case 4:
                if (t48Var.M == 0) {
                    t48Var.w.clear();
                    v28.e().k(264, new Object[0]);
                }
                v28.e().k(293, Integer.valueOf(t48Var.currentAccount));
                t48Var.getNotificationCenter().k(150, Integer.valueOf(i));
                return;
            case 5:
                jv6 jv6Var = t48Var.c;
                ArrayList arrayList = t48Var.a;
                int i2 = 0;
                boolean z = false;
                while (i2 < arrayList.size()) {
                    qh7 qh7Var = (qh7) arrayList.get(i2);
                    if (qh7Var.J && Math.abs(qh7Var.i1()) == i) {
                        arrayList.remove(i2);
                        SparseArray sparseArray = (SparseArray) jv6Var.f(qh7.E0(qh7Var.k));
                        if (sparseArray != null) {
                            sparseArray.remove(qh7Var.i1());
                            if (sparseArray.size() <= 0) {
                                jv6Var.l(qh7.E0(qh7Var.k));
                            }
                        }
                        ArrayList arrayList2 = new ArrayList();
                        arrayList2.add(Integer.valueOf(qh7Var.i1()));
                        t48Var.getMessagesStorage().F(arrayList2, qh7.E0(qh7Var.k));
                        i2--;
                        z = true;
                    }
                    i2++;
                }
                if (z) {
                    t48Var.Z(false);
                    return;
                }
                return;
            case 6:
                t48Var.getClass();
                jv6 jv6Var2 = new jv6();
                jv6Var2.k(0L, uff.a(Integer.valueOf(i)));
                t48Var.M(jv6Var2, false);
                return;
            case 7:
                if (e41.a) {
                    rk4.b("set last online from other device = " + i);
                }
                t48Var.P = i;
                return;
            default:
                t48Var.h(i);
                return;
        }
    }
}
