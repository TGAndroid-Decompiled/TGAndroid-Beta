package defpackage;

import java.util.ArrayList;
public final class r87 implements Runnable {
    public final byte a;
    public final ce7 b;
    public final ArrayList c;

    public r87(ce7 ce7Var, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = ce7Var;
        this.c = arrayList;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ArrayList arrayList = this.c;
        ce7 ce7Var = this.b;
        switch (b) {
            case 0:
                gl.d3(new r87(ce7Var, arrayList, (byte) 2));
                return;
            case 1:
                gl.d3(new r87(ce7Var, arrayList, (byte) 3));
                return;
            case 2:
                ce7Var.getNotificationsController().K(arrayList, true, false, null);
                return;
            case 3:
                ce7Var.getNotificationsController().K(arrayList, true, false, null);
                return;
            case 4:
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    ce7Var.getNotificationCenter().k(80, arrayList.get(i));
                }
                return;
            case 5:
                break;
            case 6:
                ce7Var.getNotificationsController().K(arrayList, true, false, null);
                return;
            case 7:
                gl.d3(new r87(ce7Var, arrayList, (byte) 8));
                return;
            default:
                ce7Var.getNotificationsController().K(arrayList, true, false, null);
                return;
        }
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            ce7Var.n4(ce7Var.j1(-((Long) arrayList.get(i2)).longValue()), 0L);
        }
    }
}
