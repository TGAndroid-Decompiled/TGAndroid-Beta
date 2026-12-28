package defpackage;

import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.ui.SecretMediaViewer;
public final class bi7 implements Runnable {
    public final byte a;
    public final gj7 b;
    public final xo6 c;
    public final xo6 d;

    public bi7(gj7 gj7Var, xo6 xo6Var, xo6 xo6Var2, byte b) {
        this.a = b;
        this.b = gj7Var;
        this.c = xo6Var;
        this.d = xo6Var2;
    }

    @Override
    public final void run() {
        boolean z;
        char c;
        ArrayList arrayList;
        boolean z2;
        xa7 xa7Var = null;
        char c2 = 0;
        switch (this.a) {
            case 0:
                gj7 gj7Var = this.b;
                xo6 xo6Var = this.c;
                xo6 xo6Var2 = this.d;
                if (xo6Var != null) {
                    int i = 0;
                    for (int m = xo6Var.m(); i < m; m = m) {
                        ArrayList arrayList2 = (ArrayList) xo6Var.n(i);
                        long j = xo6Var.j(i);
                        if (!arrayList2.isEmpty() && ((Integer) arrayList2.get(0)).intValue() > 0) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        gj7Var.Y(arrayList2, null, null, j, true, 0, z2, 0L, null, 0);
                        i++;
                    }
                }
                if (xo6Var2 != null) {
                    if (SecretMediaViewer.e() && SecretMediaViewer.d().s) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z) {
                        xa7Var = SecretMediaViewer.d().j0;
                    }
                    int m2 = xo6Var2.m();
                    int i2 = 0;
                    while (i2 < m2) {
                        long j2 = xo6Var2.j(i2);
                        ArrayList arrayList3 = (ArrayList) xo6Var2.n(i2);
                        if (z && xa7Var != null && xa7Var.K1 == gj7Var.currentAccount && xa7.E0(xa7Var.k) == j2 && arrayList3.contains(Integer.valueOf(xa7Var.j1()))) {
                            int j1 = xa7Var.j1();
                            arrayList3.remove(Integer.valueOf(j1));
                            xa7Var.I0 = true;
                            long T = gj7Var.T(j1, j2);
                            arrayList = arrayList3;
                            gj7 gj7Var2 = gj7Var;
                            c = c2;
                            gj7Var = gj7Var2;
                            SecretMediaViewer.d().r1 = new n50(gj7Var2, T, j2, j1, (byte) 4);
                            yv7 notificationCenter = gj7Var.getNotificationCenter();
                            Object[] objArr = new Object[1];
                            objArr[c] = xa7Var.k;
                            notificationCenter.k(51, objArr);
                        } else {
                            c = c2;
                            arrayList = arrayList3;
                        }
                        if (!arrayList.isEmpty()) {
                            xl7 messagesStorage = gj7Var.getMessagesStorage();
                            messagesStorage.a.b(new dl7(messagesStorage, arrayList, j2, (byte) 1));
                        }
                        i2++;
                        c2 = c;
                    }
                }
                Utilities.d.b(new bi7(gj7Var, xo6Var, xo6Var2, (byte) 3));
                return;
            case 1:
                gj7 gj7Var3 = this.b;
                xo6 xo6Var3 = this.c;
                xo6 xo6Var4 = this.d;
                gj7Var3.c0 = xo6Var3;
                gj7Var3.d0 = xo6Var4;
                return;
            case 2:
                gj7 gj7Var4 = this.b;
                xo6 xo6Var5 = this.c;
                xo6 xo6Var6 = this.d;
                gj7Var4.R1 = true;
                xl7 messagesStorage2 = gj7Var4.getMessagesStorage();
                messagesStorage2.a.b(new jg7(messagesStorage2, xo6Var5, xo6Var6, (byte) 6));
                return;
            default:
                gj7 gj7Var5 = this.b;
                Utilities.d.b(new bi7(gj7Var5, this.c, this.d, (byte) 2));
                gj7Var5.S1 = 0;
                gj7Var5.T1 = null;
                gj7Var5.U1 = null;
                return;
        }
    }
}
