package defpackage;

import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.ui.SecretMediaViewer;
public final class k87 implements Runnable {
    public final byte a;
    public final ce7 b;
    public final ej6 c;
    public final ej6 d;

    public k87(ce7 ce7Var, ej6 ej6Var, ej6 ej6Var2, byte b) {
        this.a = b;
        this.b = ce7Var;
        this.c = ej6Var;
        this.d = ej6Var2;
    }

    @Override
    public final void run() {
        boolean z;
        char c;
        ArrayList arrayList;
        boolean z2;
        y57 y57Var = null;
        char c2 = 0;
        switch (this.a) {
            case 0:
                ce7 ce7Var = this.b;
                ej6 ej6Var = this.c;
                ej6 ej6Var2 = this.d;
                if (ej6Var != null) {
                    int i = 0;
                    for (int m = ej6Var.m(); i < m; m = m) {
                        ArrayList arrayList2 = (ArrayList) ej6Var.n(i);
                        long j = ej6Var.j(i);
                        if (!arrayList2.isEmpty() && ((Integer) arrayList2.get(0)).intValue() > 0) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        ce7Var.Y(arrayList2, null, null, j, true, 0, z2, 0L, null, 0);
                        i++;
                    }
                }
                if (ej6Var2 != null) {
                    if (SecretMediaViewer.e() && SecretMediaViewer.d().s) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z) {
                        y57Var = SecretMediaViewer.d().g0;
                    }
                    int m2 = ej6Var2.m();
                    int i2 = 0;
                    while (i2 < m2) {
                        long j2 = ej6Var2.j(i2);
                        ArrayList arrayList3 = (ArrayList) ej6Var2.n(i2);
                        if (z && y57Var != null && y57Var.K1 == ce7Var.currentAccount && y57.B0(y57Var.k) == j2 && arrayList3.contains(Integer.valueOf(y57Var.e1()))) {
                            int e1 = y57Var.e1();
                            arrayList3.remove(Integer.valueOf(e1));
                            y57Var.I0 = true;
                            long T = ce7Var.T(e1, j2);
                            arrayList = arrayList3;
                            ce7 ce7Var2 = ce7Var;
                            c = c2;
                            ce7Var = ce7Var2;
                            SecretMediaViewer.d().o1 = new l30(ce7Var2, T, j2, e1, (byte) 4);
                            ep7 notificationCenter = ce7Var.getNotificationCenter();
                            Object[] objArr = new Object[1];
                            objArr[c] = y57Var.k;
                            notificationCenter.k(49, objArr);
                        } else {
                            c = c2;
                            arrayList = arrayList3;
                        }
                        if (!arrayList.isEmpty()) {
                            rg7 messagesStorage = ce7Var.getMessagesStorage();
                            messagesStorage.a.c(new ag7(messagesStorage, arrayList, j2, (byte) 2));
                        }
                        i2++;
                        c2 = c;
                    }
                }
                Utilities.d.c(new k87(ce7Var, ej6Var, ej6Var2, (byte) 3));
                return;
            case 1:
                ce7 ce7Var3 = this.b;
                ej6 ej6Var3 = this.c;
                ej6 ej6Var4 = this.d;
                ce7Var3.X = ej6Var3;
                ce7Var3.Y = ej6Var4;
                return;
            case 2:
                ce7 ce7Var4 = this.b;
                ej6 ej6Var5 = this.c;
                ej6 ej6Var6 = this.d;
                ce7Var4.M1 = true;
                rg7 messagesStorage2 = ce7Var4.getMessagesStorage();
                messagesStorage2.a.c(new oe7(messagesStorage2, ej6Var5, ej6Var6, (byte) 1));
                return;
            default:
                ce7 ce7Var5 = this.b;
                Utilities.d.c(new k87(ce7Var5, this.c, this.d, (byte) 2));
                ce7Var5.N1 = 0;
                ce7Var5.O1 = null;
                ce7Var5.P1 = null;
                return;
        }
    }
}
