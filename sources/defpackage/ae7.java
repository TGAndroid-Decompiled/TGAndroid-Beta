package defpackage;

import java.util.ArrayList;
public final class ae7 implements Runnable {
    public final byte a;
    public final mj7 b;
    public final ArrayList c;

    public ae7(mj7 mj7Var, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = mj7Var;
        this.c = arrayList;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ArrayList arrayList = this.c;
        mj7 mj7Var = this.b;
        switch (b) {
            case 0:
                bm.f3(new ae7(mj7Var, arrayList, (byte) 2));
                return;
            case 1:
                bm.f3(new ae7(mj7Var, arrayList, (byte) 4));
                return;
            case 2:
                mj7Var.getNotificationsController().K(arrayList, true, false, null);
                return;
            case 3:
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    mj7Var.getNotificationCenter().k(82, arrayList.get(i));
                }
                return;
            case 4:
                mj7Var.getNotificationsController().K(arrayList, true, false, null);
                return;
            case 5:
                break;
            case 6:
                mj7Var.getNotificationsController().K(arrayList, true, false, null);
                return;
            case 7:
                bm.f3(new ae7(mj7Var, arrayList, (byte) 8));
                return;
            default:
                mj7Var.getNotificationsController().K(arrayList, true, false, null);
                return;
        }
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            mj7Var.o4(mj7Var.j1(-((Long) arrayList.get(i2)).longValue()), 0L);
        }
    }
}
