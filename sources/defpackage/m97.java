package defpackage;

import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.ui.SecretMediaViewer;
public final class m97 implements Runnable {
    public final byte a;
    public final ef7 b;
    public final ik6 c;
    public final ik6 d;

    public m97(ef7 ef7Var, ik6 ik6Var, ik6 ik6Var2, byte b) {
        this.a = b;
        this.b = ef7Var;
        this.c = ik6Var;
        this.d = ik6Var2;
    }

    @Override
    public final void run() {
        boolean z;
        char c;
        ArrayList arrayList;
        boolean z2;
        a77 a77Var = null;
        char c2 = 0;
        switch (this.a) {
            case 0:
                ef7 ef7Var = this.b;
                ik6 ik6Var = this.c;
                ik6 ik6Var2 = this.d;
                if (ik6Var != null) {
                    int i = 0;
                    for (int m = ik6Var.m(); i < m; m = m) {
                        ArrayList arrayList2 = (ArrayList) ik6Var.n(i);
                        long j = ik6Var.j(i);
                        if (!arrayList2.isEmpty() && ((Integer) arrayList2.get(0)).intValue() > 0) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        ef7Var.Y(arrayList2, null, null, j, true, 0, z2, 0L, null, 0);
                        i++;
                    }
                }
                if (ik6Var2 != null) {
                    if (SecretMediaViewer.e() && SecretMediaViewer.d().s) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z) {
                        a77Var = SecretMediaViewer.d().g0;
                    }
                    int m2 = ik6Var2.m();
                    int i2 = 0;
                    while (i2 < m2) {
                        long j2 = ik6Var2.j(i2);
                        ArrayList arrayList3 = (ArrayList) ik6Var2.n(i2);
                        if (z && a77Var != null && a77Var.K1 == ef7Var.currentAccount && a77.B0(a77Var.k) == j2 && arrayList3.contains(Integer.valueOf(a77Var.e1()))) {
                            int e1 = a77Var.e1();
                            arrayList3.remove(Integer.valueOf(e1));
                            a77Var.I0 = true;
                            long T = ef7Var.T(e1, j2);
                            arrayList = arrayList3;
                            ef7 ef7Var2 = ef7Var;
                            c = c2;
                            ef7Var = ef7Var2;
                            SecretMediaViewer.d().o1 = new l30(ef7Var2, T, j2, e1, (byte) 4);
                            lq7 notificationCenter = ef7Var.getNotificationCenter();
                            Object[] objArr = new Object[1];
                            objArr[c] = a77Var.k;
                            notificationCenter.k(49, objArr);
                        } else {
                            c = c2;
                            arrayList = arrayList3;
                        }
                        if (!arrayList.isEmpty()) {
                            uh7 messagesStorage = ef7Var.getMessagesStorage();
                            messagesStorage.a.c(new dh7(messagesStorage, arrayList, j2, (byte) 2));
                        }
                        i2++;
                        c2 = c;
                    }
                }
                Utilities.d.c(new m97(ef7Var, ik6Var, ik6Var2, (byte) 3));
                return;
            case 1:
                ef7 ef7Var3 = this.b;
                ik6 ik6Var3 = this.c;
                ik6 ik6Var4 = this.d;
                ef7Var3.X = ik6Var3;
                ef7Var3.Y = ik6Var4;
                return;
            case 2:
                ef7 ef7Var4 = this.b;
                ik6 ik6Var5 = this.c;
                ik6 ik6Var6 = this.d;
                ef7Var4.M1 = true;
                uh7 messagesStorage2 = ef7Var4.getMessagesStorage();
                messagesStorage2.a.c(new qf7(messagesStorage2, ik6Var5, ik6Var6, (byte) 1));
                return;
            default:
                ef7 ef7Var5 = this.b;
                Utilities.d.c(new m97(ef7Var5, this.c, this.d, (byte) 2));
                ef7Var5.N1 = 0;
                ef7Var5.O1 = null;
                ef7Var5.P1 = null;
                return;
        }
    }
}
