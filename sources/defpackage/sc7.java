package defpackage;

import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.ui.SecretMediaViewer;
public final class sc7 implements Runnable {
    public final byte a;
    public final li7 b;
    public final vn6 c;
    public final vn6 d;

    public sc7(li7 li7Var, vn6 vn6Var, vn6 vn6Var2, byte b) {
        this.a = b;
        this.b = li7Var;
        this.c = vn6Var;
        this.d = vn6Var2;
    }

    @Override
    public final void run() {
        boolean z;
        char c;
        ArrayList arrayList;
        boolean z2;
        ca7 ca7Var = null;
        char c2 = 0;
        switch (this.a) {
            case 0:
                li7 li7Var = this.b;
                vn6 vn6Var = this.c;
                vn6 vn6Var2 = this.d;
                if (vn6Var != null) {
                    int m = vn6Var.m();
                    for (int i = 0; i < m; i++) {
                        ArrayList arrayList2 = (ArrayList) vn6Var.n(i);
                        long j = vn6Var.j(i);
                        if (!arrayList2.isEmpty() && ((Integer) arrayList2.get(0)).intValue() > 0) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        li7Var.Y(arrayList2, null, null, j, true, 0, z2, 0L, null, 0);
                    }
                }
                if (vn6Var2 != null) {
                    if (SecretMediaViewer.e() && SecretMediaViewer.d().s) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z) {
                        ca7Var = SecretMediaViewer.d().g0;
                    }
                    int m2 = vn6Var2.m();
                    int i2 = 0;
                    while (i2 < m2) {
                        long j2 = vn6Var2.j(i2);
                        ArrayList arrayList3 = (ArrayList) vn6Var2.n(i2);
                        if (z && ca7Var != null && ca7Var.K1 == li7Var.currentAccount && ca7.B0(ca7Var.k) == j2 && arrayList3.contains(Integer.valueOf(ca7Var.f1()))) {
                            int f1 = ca7Var.f1();
                            arrayList3.remove(Integer.valueOf(f1));
                            ca7Var.I0 = true;
                            long T = li7Var.T(f1, j2);
                            arrayList = arrayList3;
                            li7 li7Var2 = li7Var;
                            c = c2;
                            li7Var = li7Var2;
                            SecretMediaViewer.d().o1 = new t40(li7Var2, T, j2, f1, (byte) 4);
                            ru7 notificationCenter = li7Var.getNotificationCenter();
                            Object[] objArr = new Object[1];
                            objArr[c] = ca7Var.k;
                            notificationCenter.k(51, objArr);
                        } else {
                            c = c2;
                            arrayList = arrayList3;
                        }
                        if (!arrayList.isEmpty()) {
                            zk7 messagesStorage = li7Var.getMessagesStorage();
                            messagesStorage.a.b(new hk7(messagesStorage, arrayList, j2, (byte) 2));
                        }
                        i2++;
                        c2 = c;
                    }
                }
                Utilities.d.b(new sc7(li7Var, vn6Var, vn6Var2, (byte) 3));
                return;
            case 1:
                li7 li7Var3 = this.b;
                vn6 vn6Var3 = this.c;
                vn6 vn6Var4 = this.d;
                li7Var3.Z = vn6Var3;
                li7Var3.a0 = vn6Var4;
                return;
            case 2:
                li7 li7Var4 = this.b;
                vn6 vn6Var5 = this.c;
                vn6 vn6Var6 = this.d;
                li7Var4.O1 = true;
                zk7 messagesStorage2 = li7Var4.getMessagesStorage();
                messagesStorage2.a.b(new fi7(messagesStorage2, vn6Var5, vn6Var6, (byte) 2));
                return;
            default:
                li7 li7Var5 = this.b;
                Utilities.d.b(new sc7(li7Var5, this.c, this.d, (byte) 2));
                li7Var5.P1 = 0;
                li7Var5.Q1 = null;
                li7Var5.R1 = null;
                return;
        }
    }
}
