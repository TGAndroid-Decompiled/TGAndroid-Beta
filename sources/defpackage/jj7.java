package defpackage;

import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.ui.SecretMediaViewer;
public final class jj7 implements Runnable {
    public final byte a;
    public final pk7 b;
    public final kp6 c;
    public final kp6 d;

    public jj7(pk7 pk7Var, kp6 kp6Var, kp6 kp6Var2, byte b) {
        this.a = b;
        this.b = pk7Var;
        this.c = kp6Var;
        this.d = kp6Var2;
    }

    @Override
    public final void run() {
        boolean z;
        char c;
        ArrayList arrayList;
        boolean z2;
        fc7 fc7Var = null;
        char c2 = 0;
        switch (this.a) {
            case 0:
                pk7 pk7Var = this.b;
                kp6 kp6Var = this.c;
                kp6 kp6Var2 = this.d;
                if (kp6Var != null) {
                    int i = 0;
                    for (int m = kp6Var.m(); i < m; m = m) {
                        ArrayList arrayList2 = (ArrayList) kp6Var.n(i);
                        long j = kp6Var.j(i);
                        if (!arrayList2.isEmpty() && ((Integer) arrayList2.get(0)).intValue() > 0) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        pk7Var.Y(arrayList2, null, null, j, true, 0, z2, 0L, null, 0);
                        i++;
                    }
                }
                if (kp6Var2 != null) {
                    if (SecretMediaViewer.e() && SecretMediaViewer.d().s) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z) {
                        fc7Var = SecretMediaViewer.d().g0;
                    }
                    int m2 = kp6Var2.m();
                    int i2 = 0;
                    while (i2 < m2) {
                        long j2 = kp6Var2.j(i2);
                        ArrayList arrayList3 = (ArrayList) kp6Var2.n(i2);
                        if (z && fc7Var != null && fc7Var.K1 == pk7Var.currentAccount && fc7.E0(fc7Var.k) == j2 && arrayList3.contains(Integer.valueOf(fc7Var.i1()))) {
                            int i1 = fc7Var.i1();
                            arrayList3.remove(Integer.valueOf(i1));
                            fc7Var.I0 = true;
                            long T = pk7Var.T(i1, j2);
                            arrayList = arrayList3;
                            pk7 pk7Var2 = pk7Var;
                            c = c2;
                            pk7Var = pk7Var2;
                            SecretMediaViewer.d().o1 = new u40(pk7Var2, T, j2, i1, (byte) 4);
                            xw7 notificationCenter = pk7Var.getNotificationCenter();
                            Object[] objArr = new Object[1];
                            objArr[c] = fc7Var.k;
                            notificationCenter.k(51, objArr);
                        } else {
                            c = c2;
                            arrayList = arrayList3;
                        }
                        if (!arrayList.isEmpty()) {
                            en7 messagesStorage = pk7Var.getMessagesStorage();
                            messagesStorage.a.b(new mm7(messagesStorage, arrayList, j2, (byte) 1));
                        }
                        i2++;
                        c2 = c;
                    }
                }
                Utilities.d.b(new jj7(pk7Var, kp6Var, kp6Var2, (byte) 3));
                return;
            case 1:
                pk7 pk7Var3 = this.b;
                kp6 kp6Var3 = this.c;
                kp6 kp6Var4 = this.d;
                pk7Var3.Z = kp6Var3;
                pk7Var3.a0 = kp6Var4;
                return;
            case 2:
                pk7 pk7Var4 = this.b;
                kp6 kp6Var5 = this.c;
                kp6 kp6Var6 = this.d;
                pk7Var4.O1 = true;
                en7 messagesStorage2 = pk7Var4.getMessagesStorage();
                messagesStorage2.a.b(new ki7(messagesStorage2, kp6Var5, kp6Var6, (byte) 5));
                return;
            default:
                pk7 pk7Var5 = this.b;
                Utilities.d.b(new jj7(pk7Var5, this.c, this.d, (byte) 2));
                pk7Var5.P1 = 0;
                pk7Var5.Q1 = null;
                pk7Var5.R1 = null;
                return;
        }
    }
}
