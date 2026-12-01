package defpackage;

import android.util.SparseArray;
import java.util.ArrayList;
public final class et7 implements Runnable {
    public final byte a;
    public final lt7 b;
    public final int c;

    public et7(lt7 lt7Var, int i, byte b) {
        this.a = b;
        this.b = lt7Var;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        lt7 lt7Var = this.b;
        switch (b) {
            case 0:
                lt7Var.getClass();
                kr7.e().k(287, Integer.valueOf(lt7Var.currentAccount));
                lt7Var.getNotificationCenter().k(148, Integer.valueOf(i));
                return;
            case 1:
                kr7.e().k(287, Integer.valueOf(lt7Var.currentAccount));
                lt7Var.getNotificationCenter().k(148, Integer.valueOf(i));
                return;
            case 2:
                kr7.e().k(287, Integer.valueOf(lt7Var.currentAccount));
                lt7Var.getNotificationCenter().k(148, Integer.valueOf(i));
                return;
            case 3:
                kr7.e().k(287, Integer.valueOf(lt7Var.currentAccount));
                lt7Var.getNotificationCenter().k(148, Integer.valueOf(i));
                return;
            case 4:
                if (lt7Var.J == 0) {
                    lt7Var.w.clear();
                    kr7.e().k(258, new Object[0]);
                }
                kr7.e().k(287, Integer.valueOf(lt7Var.currentAccount));
                lt7Var.getNotificationCenter().k(148, Integer.valueOf(i));
                return;
            case 5:
                fl6 fl6Var = lt7Var.c;
                ArrayList arrayList = lt7Var.a;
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
                        lt7Var.getMessagesStorage().F(arrayList2, z77.B0(z77Var.k));
                        i2--;
                        z = true;
                    }
                    i2++;
                }
                if (z) {
                    lt7Var.Z(false);
                    return;
                }
                return;
            case 6:
                lt7Var.getClass();
                fl6 fl6Var2 = new fl6();
                fl6Var2.k(0L, iye.a(Integer.valueOf(i)));
                lt7Var.M(fl6Var2, false);
                return;
            case 7:
                if (r11.a) {
                    zd4.b("set last online from other device = " + i);
                }
                lt7Var.M = i;
                return;
            default:
                lt7Var.h(i);
                return;
        }
    }
}
