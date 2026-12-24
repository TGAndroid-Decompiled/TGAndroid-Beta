package defpackage;

import java.util.ArrayList;
public final class el7 implements Runnable {
    public final byte a;
    public final pq7 b;
    public final ArrayList c;

    public el7(pq7 pq7Var, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = pq7Var;
        this.c = arrayList;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ArrayList arrayList = this.c;
        pq7 pq7Var = this.b;
        switch (b) {
            case 0:
                cn.g3(new el7(pq7Var, arrayList, (byte) 3));
                return;
            case 1:
                pq7Var.getNotificationsController().K(arrayList, true, false, null);
                return;
            case 2:
                cn.g3(new el7(pq7Var, arrayList, (byte) 6));
                return;
            case 3:
                pq7Var.getNotificationsController().K(arrayList, true, false, null);
                return;
            case 4:
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    pq7Var.getNotificationCenter().k(82, arrayList.get(i));
                }
                return;
            case 5:
                break;
            case 6:
                pq7Var.getNotificationsController().K(arrayList, true, false, null);
                return;
            case 7:
                pq7Var.getNotificationsController().K(arrayList, true, false, null);
                return;
            default:
                cn.g3(new el7(pq7Var, arrayList, (byte) 1));
                return;
        }
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            pq7Var.s4(pq7Var.m1(-((Long) arrayList.get(i2)).longValue()), 0L);
        }
    }
}
