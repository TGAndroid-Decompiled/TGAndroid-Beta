package defpackage;

import java.util.ArrayList;
public final class ok7 implements Runnable {
    public final byte a;
    public final cq7 b;
    public final ArrayList c;

    public ok7(cq7 cq7Var, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = cq7Var;
        this.c = arrayList;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ArrayList arrayList = this.c;
        cq7 cq7Var = this.b;
        switch (b) {
            case 0:
                cn.g3(new ok7(cq7Var, arrayList, (byte) 3));
                return;
            case 1:
                cq7Var.getNotificationsController().K(arrayList, true, false, null);
                return;
            case 2:
                cn.g3(new ok7(cq7Var, arrayList, (byte) 6));
                return;
            case 3:
                cq7Var.getNotificationsController().K(arrayList, true, false, null);
                return;
            case 4:
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    cq7Var.getNotificationCenter().k(82, arrayList.get(i));
                }
                return;
            case 5:
                break;
            case 6:
                cq7Var.getNotificationsController().K(arrayList, true, false, null);
                return;
            case 7:
                cq7Var.getNotificationsController().K(arrayList, true, false, null);
                return;
            default:
                cn.g3(new ok7(cq7Var, arrayList, (byte) 1));
                return;
        }
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            cq7Var.t4(cq7Var.n1(-((Long) arrayList.get(i2)).longValue()), 0L);
        }
    }
}
