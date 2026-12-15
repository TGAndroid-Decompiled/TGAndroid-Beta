package defpackage;

import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.ui.SecretMediaViewer;
public final class pd7 implements Runnable {
    public final byte a;
    public final ij7 b;
    public final ro6 c;
    public final ro6 d;

    public pd7(ij7 ij7Var, ro6 ro6Var, ro6 ro6Var2, byte b) {
        this.a = b;
        this.b = ij7Var;
        this.c = ro6Var;
        this.d = ro6Var2;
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
                ij7 ij7Var = this.b;
                ro6 ro6Var = this.c;
                ro6 ro6Var2 = this.d;
                if (ro6Var != null) {
                    int m = ro6Var.m();
                    for (int i = 0; i < m; i++) {
                        ArrayList arrayList2 = (ArrayList) ro6Var.n(i);
                        long j = ro6Var.j(i);
                        if (!arrayList2.isEmpty() && ((Integer) arrayList2.get(0)).intValue() > 0) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        ij7Var.Y(arrayList2, null, null, j, true, 0, z2, 0L, null, 0);
                    }
                }
                if (ro6Var2 != null) {
                    if (SecretMediaViewer.e() && SecretMediaViewer.d().s) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z) {
                        xa7Var = SecretMediaViewer.d().g0;
                    }
                    int m2 = ro6Var2.m();
                    int i2 = 0;
                    while (i2 < m2) {
                        long j2 = ro6Var2.j(i2);
                        ArrayList arrayList3 = (ArrayList) ro6Var2.n(i2);
                        if (z && xa7Var != null && xa7Var.K1 == ij7Var.currentAccount && xa7.B0(xa7Var.k) == j2 && arrayList3.contains(Integer.valueOf(xa7Var.f1()))) {
                            int f1 = xa7Var.f1();
                            arrayList3.remove(Integer.valueOf(f1));
                            xa7Var.I0 = true;
                            long T = ij7Var.T(f1, j2);
                            arrayList = arrayList3;
                            ij7 ij7Var2 = ij7Var;
                            c = c2;
                            ij7Var = ij7Var2;
                            SecretMediaViewer.d().o1 = new u40(ij7Var2, T, j2, f1, (byte) 4);
                            ov7 notificationCenter = ij7Var.getNotificationCenter();
                            Object[] objArr = new Object[1];
                            objArr[c] = xa7Var.k;
                            notificationCenter.k(51, objArr);
                        } else {
                            c = c2;
                            arrayList = arrayList3;
                        }
                        if (!arrayList.isEmpty()) {
                            wl7 messagesStorage = ij7Var.getMessagesStorage();
                            messagesStorage.a.b(new el7(messagesStorage, arrayList, j2, (byte) 2));
                        }
                        i2++;
                        c2 = c;
                    }
                }
                Utilities.d.b(new pd7(ij7Var, ro6Var, ro6Var2, (byte) 3));
                return;
            case 1:
                ij7 ij7Var3 = this.b;
                ro6 ro6Var3 = this.c;
                ro6 ro6Var4 = this.d;
                ij7Var3.Z = ro6Var3;
                ij7Var3.a0 = ro6Var4;
                return;
            case 2:
                ij7 ij7Var4 = this.b;
                ro6 ro6Var5 = this.c;
                ro6 ro6Var6 = this.d;
                ij7Var4.O1 = true;
                wl7 messagesStorage2 = ij7Var4.getMessagesStorage();
                messagesStorage2.a.b(new cj7(messagesStorage2, ro6Var5, ro6Var6, (byte) 2));
                return;
            default:
                ij7 ij7Var5 = this.b;
                Utilities.d.b(new pd7(ij7Var5, this.c, this.d, (byte) 2));
                ij7Var5.P1 = 0;
                ij7Var5.Q1 = null;
                ij7Var5.R1 = null;
                return;
        }
    }
}
