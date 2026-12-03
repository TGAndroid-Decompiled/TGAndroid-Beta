package defpackage;

import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.ui.SecretMediaViewer;
public final class fb7 implements Runnable {
    public final byte a;
    public final yg7 b;
    public final zl6 c;
    public final zl6 d;

    public fb7(yg7 yg7Var, zl6 zl6Var, zl6 zl6Var2, byte b) {
        this.a = b;
        this.b = yg7Var;
        this.c = zl6Var;
        this.d = zl6Var2;
    }

    @Override
    public final void run() {
        boolean z;
        char c;
        ArrayList arrayList;
        boolean z2;
        s87 s87Var = null;
        char c2 = 0;
        switch (this.a) {
            case 0:
                yg7 yg7Var = this.b;
                zl6 zl6Var = this.c;
                zl6 zl6Var2 = this.d;
                if (zl6Var != null) {
                    int i = 0;
                    for (int m = zl6Var.m(); i < m; m = m) {
                        ArrayList arrayList2 = (ArrayList) zl6Var.n(i);
                        long j = zl6Var.j(i);
                        if (!arrayList2.isEmpty() && ((Integer) arrayList2.get(0)).intValue() > 0) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        yg7Var.Y(arrayList2, null, null, j, true, 0, z2, 0L, null, 0);
                        i++;
                    }
                }
                if (zl6Var2 != null) {
                    if (SecretMediaViewer.e() && SecretMediaViewer.d().s) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z) {
                        s87Var = SecretMediaViewer.d().g0;
                    }
                    int m2 = zl6Var2.m();
                    int i2 = 0;
                    while (i2 < m2) {
                        long j2 = zl6Var2.j(i2);
                        ArrayList arrayList3 = (ArrayList) zl6Var2.n(i2);
                        if (z && s87Var != null && s87Var.K1 == yg7Var.currentAccount && s87.B0(s87Var.k) == j2 && arrayList3.contains(Integer.valueOf(s87Var.e1()))) {
                            int e1 = s87Var.e1();
                            arrayList3.remove(Integer.valueOf(e1));
                            s87Var.I0 = true;
                            long T = yg7Var.T(e1, j2);
                            arrayList = arrayList3;
                            yg7 yg7Var2 = yg7Var;
                            c = c2;
                            yg7Var = yg7Var2;
                            SecretMediaViewer.d().o1 = new i40(yg7Var2, T, j2, e1, (byte) 4);
                            ds7 notificationCenter = yg7Var.getNotificationCenter();
                            Object[] objArr = new Object[1];
                            objArr[c] = s87Var.k;
                            notificationCenter.k(49, objArr);
                        } else {
                            c = c2;
                            arrayList = arrayList3;
                        }
                        if (!arrayList.isEmpty()) {
                            oj7 messagesStorage = yg7Var.getMessagesStorage();
                            messagesStorage.a.c(new wi7(messagesStorage, arrayList, j2, (byte) 2));
                        }
                        i2++;
                        c2 = c;
                    }
                }
                Utilities.d.c(new fb7(yg7Var, zl6Var, zl6Var2, (byte) 3));
                return;
            case 1:
                yg7 yg7Var3 = this.b;
                zl6 zl6Var3 = this.c;
                zl6 zl6Var4 = this.d;
                yg7Var3.X = zl6Var3;
                yg7Var3.Y = zl6Var4;
                return;
            case 2:
                yg7 yg7Var4 = this.b;
                zl6 zl6Var5 = this.c;
                zl6 zl6Var6 = this.d;
                yg7Var4.M1 = true;
                oj7 messagesStorage2 = yg7Var4.getMessagesStorage();
                messagesStorage2.a.c(new th7(messagesStorage2, zl6Var5, zl6Var6, (byte) 0));
                return;
            default:
                yg7 yg7Var5 = this.b;
                Utilities.d.c(new fb7(yg7Var5, this.c, this.d, (byte) 2));
                yg7Var5.N1 = 0;
                yg7Var5.O1 = null;
                yg7Var5.P1 = null;
                return;
        }
    }
}
