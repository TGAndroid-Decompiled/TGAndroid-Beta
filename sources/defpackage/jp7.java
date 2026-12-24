package defpackage;

import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.ui.SecretMediaViewer;
public final class jp7 implements Runnable {
    public final byte a;
    public final pq7 b;
    public final mv6 c;
    public final mv6 d;

    public jp7(pq7 pq7Var, mv6 mv6Var, mv6 mv6Var2, byte b) {
        this.a = b;
        this.b = pq7Var;
        this.c = mv6Var;
        this.d = mv6Var2;
    }

    @Override
    public final void run() {
        boolean z;
        char c;
        ArrayList arrayList;
        boolean z2;
        fi7 fi7Var = null;
        char c2 = 0;
        switch (this.a) {
            case 0:
                pq7 pq7Var = this.b;
                mv6 mv6Var = this.c;
                mv6 mv6Var2 = this.d;
                if (mv6Var != null) {
                    int i = 0;
                    for (int m = mv6Var.m(); i < m; m = m) {
                        ArrayList arrayList2 = (ArrayList) mv6Var.n(i);
                        long j = mv6Var.j(i);
                        if (!arrayList2.isEmpty() && ((Integer) arrayList2.get(0)).intValue() > 0) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        pq7Var.Y(arrayList2, null, null, j, true, 0, z2, 0L, null, 0);
                        i++;
                    }
                }
                if (mv6Var2 != null) {
                    if (SecretMediaViewer.e() && SecretMediaViewer.d().s) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z) {
                        fi7Var = SecretMediaViewer.d().j0;
                    }
                    int m2 = mv6Var2.m();
                    int i2 = 0;
                    while (i2 < m2) {
                        long j2 = mv6Var2.j(i2);
                        ArrayList arrayList3 = (ArrayList) mv6Var2.n(i2);
                        if (z && fi7Var != null && fi7Var.K1 == pq7Var.currentAccount && fi7.E0(fi7Var.k) == j2 && arrayList3.contains(Integer.valueOf(fi7Var.i1()))) {
                            int i1 = fi7Var.i1();
                            arrayList3.remove(Integer.valueOf(i1));
                            fi7Var.I0 = true;
                            long T = pq7Var.T(i1, j2);
                            arrayList = arrayList3;
                            pq7 pq7Var2 = pq7Var;
                            c = c2;
                            pq7Var = pq7Var2;
                            SecretMediaViewer.d().r1 = new e60(pq7Var2, T, j2, i1, (byte) 4);
                            j38 notificationCenter = pq7Var.getNotificationCenter();
                            Object[] objArr = new Object[1];
                            objArr[c] = fi7Var.k;
                            notificationCenter.k(51, objArr);
                        } else {
                            c = c2;
                            arrayList = arrayList3;
                        }
                        if (!arrayList.isEmpty()) {
                            et7 messagesStorage = pq7Var.getMessagesStorage();
                            messagesStorage.a.b(new ms7(messagesStorage, arrayList, j2, (byte) 1));
                        }
                        i2++;
                        c2 = c;
                    }
                }
                Utilities.d.b(new jp7(pq7Var, mv6Var, mv6Var2, (byte) 3));
                return;
            case 1:
                pq7 pq7Var3 = this.b;
                mv6 mv6Var3 = this.c;
                mv6 mv6Var4 = this.d;
                pq7Var3.c0 = mv6Var3;
                pq7Var3.d0 = mv6Var4;
                return;
            case 2:
                pq7 pq7Var4 = this.b;
                mv6 mv6Var5 = this.c;
                mv6 mv6Var6 = this.d;
                pq7Var4.R1 = true;
                et7 messagesStorage2 = pq7Var4.getMessagesStorage();
                messagesStorage2.a.b(new vn7(messagesStorage2, mv6Var5, mv6Var6, (byte) 6));
                return;
            default:
                pq7 pq7Var5 = this.b;
                Utilities.d.b(new jp7(pq7Var5, this.c, this.d, (byte) 2));
                pq7Var5.S1 = 0;
                pq7Var5.T1 = null;
                pq7Var5.U1 = null;
                return;
        }
    }
}
