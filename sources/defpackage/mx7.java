package defpackage;

import android.util.SparseArray;
import java.util.ArrayList;
public final class mx7 implements Runnable {
    public final byte a;
    public final sx7 b;
    public final int c;

    public mx7(sx7 sx7Var, int i, byte b) {
        this.a = b;
        this.b = sx7Var;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        sx7 sx7Var = this.b;
        switch (b) {
            case 0:
                sx7Var.getClass();
                uv7.e().k(289, Integer.valueOf(sx7Var.currentAccount));
                sx7Var.getNotificationCenter().k(150, Integer.valueOf(i));
                return;
            case 1:
                uv7.e().k(289, Integer.valueOf(sx7Var.currentAccount));
                sx7Var.getNotificationCenter().k(150, Integer.valueOf(i));
                return;
            case 2:
                uv7.e().k(289, Integer.valueOf(sx7Var.currentAccount));
                sx7Var.getNotificationCenter().k(150, Integer.valueOf(i));
                return;
            case 3:
                uv7.e().k(289, Integer.valueOf(sx7Var.currentAccount));
                sx7Var.getNotificationCenter().k(150, Integer.valueOf(i));
                return;
            case 4:
                if (sx7Var.J == 0) {
                    sx7Var.w.clear();
                    uv7.e().k(260, new Object[0]);
                }
                uv7.e().k(289, Integer.valueOf(sx7Var.currentAccount));
                sx7Var.getNotificationCenter().k(150, Integer.valueOf(i));
                return;
            case 5:
                wo6 wo6Var = sx7Var.c;
                ArrayList arrayList = sx7Var.a;
                int i2 = 0;
                boolean z = false;
                while (i2 < arrayList.size()) {
                    db7 db7Var = (db7) arrayList.get(i2);
                    if (db7Var.J && Math.abs(db7Var.f1()) == i) {
                        arrayList.remove(i2);
                        SparseArray sparseArray = (SparseArray) wo6Var.f(db7.B0(db7Var.k));
                        if (sparseArray != null) {
                            sparseArray.remove(db7Var.f1());
                            if (sparseArray.size() <= 0) {
                                wo6Var.l(db7.B0(db7Var.k));
                            }
                        }
                        ArrayList arrayList2 = new ArrayList();
                        arrayList2.add(Integer.valueOf(db7Var.f1()));
                        sx7Var.getMessagesStorage().F(arrayList2, db7.B0(db7Var.k));
                        i2--;
                        z = true;
                    }
                    i2++;
                }
                if (z) {
                    sx7Var.Z(false);
                    return;
                }
                return;
            case 6:
                sx7Var.getClass();
                wo6 wo6Var2 = new wo6();
                wo6Var2.k(0L, c4f.a(Integer.valueOf(i)));
                sx7Var.M(wo6Var2, false);
                return;
            case 7:
                if (o21.a) {
                    cg4.b("set last online from other device = " + i);
                }
                sx7Var.M = i;
                return;
            default:
                sx7Var.h(i);
                return;
        }
    }
}
