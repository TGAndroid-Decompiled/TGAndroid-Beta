package defpackage;

import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.ui.SecretMediaViewer;
public final class la7 implements Runnable {
    public final byte a;
    public final gg7 b;
    public final bm6 c;
    public final bm6 d;

    public la7(gg7 gg7Var, bm6 bm6Var, bm6 bm6Var2, byte b) {
        this.a = b;
        this.b = gg7Var;
        this.c = bm6Var;
        this.d = bm6Var2;
    }

    @Override
    public final void run() {
        boolean z;
        char c;
        ArrayList arrayList;
        boolean z2;
        z77 z77Var = null;
        char c2 = 0;
        switch (this.a) {
            case 0:
                gg7 gg7Var = this.b;
                bm6 bm6Var = this.c;
                bm6 bm6Var2 = this.d;
                if (bm6Var != null) {
                    int i = 0;
                    for (int m = bm6Var.m(); i < m; m = m) {
                        ArrayList arrayList2 = (ArrayList) bm6Var.n(i);
                        long j = bm6Var.j(i);
                        if (!arrayList2.isEmpty() && ((Integer) arrayList2.get(0)).intValue() > 0) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        gg7Var.Y(arrayList2, null, null, j, true, 0, z2, 0L, null, 0);
                        i++;
                    }
                }
                if (bm6Var2 != null) {
                    if (SecretMediaViewer.e() && SecretMediaViewer.d().s) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z) {
                        z77Var = SecretMediaViewer.d().j0;
                    }
                    int m2 = bm6Var2.m();
                    int i2 = 0;
                    while (i2 < m2) {
                        long j2 = bm6Var2.j(i2);
                        ArrayList arrayList3 = (ArrayList) bm6Var2.n(i2);
                        if (z && z77Var != null && z77Var.K1 == gg7Var.currentAccount && z77.E0(z77Var.k) == j2 && arrayList3.contains(Integer.valueOf(z77Var.j1()))) {
                            int j1 = z77Var.j1();
                            arrayList3.remove(Integer.valueOf(j1));
                            z77Var.I0 = true;
                            long T = gg7Var.T(j1, j2);
                            arrayList = arrayList3;
                            gg7 gg7Var2 = gg7Var;
                            c = c2;
                            gg7Var = gg7Var2;
                            SecretMediaViewer.d().r1 = new i50(gg7Var2, T, j2, j1, (byte) 4);
                            ws7 notificationCenter = gg7Var.getNotificationCenter();
                            Object[] objArr = new Object[1];
                            objArr[c] = z77Var.k;
                            notificationCenter.k(51, objArr);
                        } else {
                            c = c2;
                            arrayList = arrayList3;
                        }
                        if (!arrayList.isEmpty()) {
                            wi7 messagesStorage = gg7Var.getMessagesStorage();
                            messagesStorage.a.b(new di7(messagesStorage, arrayList, j2, (byte) 1));
                        }
                        i2++;
                        c2 = c;
                    }
                }
                Utilities.d.b(new la7(gg7Var, bm6Var, bm6Var2, (byte) 3));
                return;
            case 1:
                gg7 gg7Var3 = this.b;
                bm6 bm6Var3 = this.c;
                bm6 bm6Var4 = this.d;
                gg7Var3.c0 = bm6Var3;
                gg7Var3.d0 = bm6Var4;
                return;
            case 2:
                gg7 gg7Var4 = this.b;
                bm6 bm6Var5 = this.c;
                bm6 bm6Var6 = this.d;
                gg7Var4.R1 = true;
                wi7 messagesStorage2 = gg7Var4.getMessagesStorage();
                messagesStorage2.a.b(new xc7(messagesStorage2, bm6Var5, bm6Var6, (byte) 7));
                return;
            default:
                gg7 gg7Var5 = this.b;
                Utilities.d.b(new la7(gg7Var5, this.c, this.d, (byte) 2));
                gg7Var5.S1 = 0;
                gg7Var5.T1 = null;
                gg7Var5.U1 = null;
                return;
        }
    }
}
