package defpackage;

import java.util.ArrayList;
public final class nb7 implements Runnable {
    public final byte a;
    public final zg7 b;
    public final ArrayList c;

    public nb7(zg7 zg7Var, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = zg7Var;
        this.c = arrayList;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ArrayList arrayList = this.c;
        zg7 zg7Var = this.b;
        switch (b) {
            case 0:
                ol.d3(new nb7(zg7Var, arrayList, (byte) 2));
                return;
            case 1:
                ol.d3(new nb7(zg7Var, arrayList, (byte) 3));
                return;
            case 2:
                zg7Var.getNotificationsController().K(arrayList, true, false, null);
                return;
            case 3:
                zg7Var.getNotificationsController().K(arrayList, true, false, null);
                return;
            case 4:
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    zg7Var.getNotificationCenter().k(80, arrayList.get(i));
                }
                return;
            case 5:
                break;
            case 6:
                zg7Var.getNotificationsController().K(arrayList, true, false, null);
                return;
            case 7:
                ol.d3(new nb7(zg7Var, arrayList, (byte) 8));
                return;
            default:
                zg7Var.getNotificationsController().K(arrayList, true, false, null);
                return;
        }
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            zg7Var.m4(zg7Var.j1(-((Long) arrayList.get(i2)).longValue()), 0L);
        }
    }
}
