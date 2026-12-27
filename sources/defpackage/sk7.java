package defpackage;

import java.util.ArrayList;
public final class sk7 implements Runnable {
    public final byte a;
    public final kq7 b;
    public final ArrayList c;

    public sk7(kq7 kq7Var, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = kq7Var;
        this.c = arrayList;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ArrayList arrayList = this.c;
        kq7 kq7Var = this.b;
        switch (b) {
            case 0:
                an.h3(new sk7(kq7Var, arrayList, (byte) 1));
                return;
            case 1:
                kq7Var.getNotificationsController().K(arrayList, true, false, null);
                return;
            case 2:
                an.h3(new sk7(kq7Var, arrayList, (byte) 4));
                return;
            case 3:
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    kq7Var.getNotificationCenter().k(82, arrayList.get(i));
                }
                return;
            case 4:
                kq7Var.getNotificationsController().K(arrayList, true, false, null);
                return;
            case 5:
                break;
            case 6:
                kq7Var.getNotificationsController().K(arrayList, true, false, null);
                return;
            case 7:
                an.h3(new sk7(kq7Var, arrayList, (byte) 8));
                return;
            default:
                kq7Var.getNotificationsController().K(arrayList, true, false, null);
                return;
        }
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            kq7Var.u4(kq7Var.n1(-((Long) arrayList.get(i2)).longValue()), 0L);
        }
    }
}
