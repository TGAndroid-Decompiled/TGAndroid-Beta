package defpackage;

import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.ui.SecretMediaViewer;
public final class gb7 implements Runnable {
    public final byte a;
    public final zg7 b;
    public final am6 c;
    public final am6 d;

    public gb7(zg7 zg7Var, am6 am6Var, am6 am6Var2, byte b) {
        this.a = b;
        this.b = zg7Var;
        this.c = am6Var;
        this.d = am6Var2;
    }

    @Override
    public final void run() {
        boolean z;
        char c;
        ArrayList arrayList;
        boolean z2;
        t87 t87Var = null;
        char c2 = 0;
        switch (this.a) {
            case 0:
                zg7 zg7Var = this.b;
                am6 am6Var = this.c;
                am6 am6Var2 = this.d;
                if (am6Var != null) {
                    int i = 0;
                    for (int m = am6Var.m(); i < m; m = m) {
                        ArrayList arrayList2 = (ArrayList) am6Var.n(i);
                        long j = am6Var.j(i);
                        if (!arrayList2.isEmpty() && ((Integer) arrayList2.get(0)).intValue() > 0) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        zg7Var.Y(arrayList2, null, null, j, true, 0, z2, 0L, null, 0);
                        i++;
                    }
                }
                if (am6Var2 != null) {
                    if (SecretMediaViewer.e() && SecretMediaViewer.d().s) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z) {
                        t87Var = SecretMediaViewer.d().g0;
                    }
                    int m2 = am6Var2.m();
                    int i2 = 0;
                    while (i2 < m2) {
                        long j2 = am6Var2.j(i2);
                        ArrayList arrayList3 = (ArrayList) am6Var2.n(i2);
                        if (z && t87Var != null && t87Var.K1 == zg7Var.currentAccount && t87.B0(t87Var.k) == j2 && arrayList3.contains(Integer.valueOf(t87Var.e1()))) {
                            int e1 = t87Var.e1();
                            arrayList3.remove(Integer.valueOf(e1));
                            t87Var.I0 = true;
                            long T = zg7Var.T(e1, j2);
                            arrayList = arrayList3;
                            zg7 zg7Var2 = zg7Var;
                            c = c2;
                            zg7Var = zg7Var2;
                            SecretMediaViewer.d().o1 = new i40(zg7Var2, T, j2, e1, (byte) 4);
                            es7 notificationCenter = zg7Var.getNotificationCenter();
                            Object[] objArr = new Object[1];
                            objArr[c] = t87Var.k;
                            notificationCenter.k(49, objArr);
                        } else {
                            c = c2;
                            arrayList = arrayList3;
                        }
                        if (!arrayList.isEmpty()) {
                            pj7 messagesStorage = zg7Var.getMessagesStorage();
                            messagesStorage.a.c(new xi7(messagesStorage, arrayList, j2, (byte) 2));
                        }
                        i2++;
                        c2 = c;
                    }
                }
                Utilities.d.c(new gb7(zg7Var, am6Var, am6Var2, (byte) 3));
                return;
            case 1:
                zg7 zg7Var3 = this.b;
                am6 am6Var3 = this.c;
                am6 am6Var4 = this.d;
                zg7Var3.X = am6Var3;
                zg7Var3.Y = am6Var4;
                return;
            case 2:
                zg7 zg7Var4 = this.b;
                am6 am6Var5 = this.c;
                am6 am6Var6 = this.d;
                zg7Var4.M1 = true;
                pj7 messagesStorage2 = zg7Var4.getMessagesStorage();
                messagesStorage2.a.c(new uh7(messagesStorage2, am6Var5, am6Var6, (byte) 0));
                return;
            default:
                zg7 zg7Var5 = this.b;
                Utilities.d.c(new gb7(zg7Var5, this.c, this.d, (byte) 2));
                zg7Var5.N1 = 0;
                zg7Var5.O1 = null;
                zg7Var5.P1 = null;
                return;
        }
    }
}
