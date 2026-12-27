package defpackage;

import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.ui.SecretMediaViewer;
public final class ep7 implements Runnable {
    public final byte a;
    public final kq7 b;
    public final fv6 c;
    public final fv6 d;

    public ep7(kq7 kq7Var, fv6 fv6Var, fv6 fv6Var2, byte b) {
        this.a = b;
        this.b = kq7Var;
        this.c = fv6Var;
        this.d = fv6Var2;
    }

    @Override
    public final void run() {
        boolean z;
        char c;
        ArrayList arrayList;
        boolean z2;
        vh7 vh7Var = null;
        char c2 = 0;
        switch (this.a) {
            case 0:
                kq7 kq7Var = this.b;
                fv6 fv6Var = this.c;
                fv6 fv6Var2 = this.d;
                if (fv6Var != null) {
                    int i = 0;
                    for (int m = fv6Var.m(); i < m; m = m) {
                        ArrayList arrayList2 = (ArrayList) fv6Var.n(i);
                        long j = fv6Var.j(i);
                        if (!arrayList2.isEmpty() && ((Integer) arrayList2.get(0)).intValue() > 0) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        kq7Var.Y(arrayList2, null, null, j, true, 0, z2, 0L, null, 0);
                        i++;
                    }
                }
                if (fv6Var2 != null) {
                    if (SecretMediaViewer.e() && SecretMediaViewer.d().s) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z) {
                        vh7Var = SecretMediaViewer.d().j0;
                    }
                    int m2 = fv6Var2.m();
                    int i2 = 0;
                    while (i2 < m2) {
                        long j2 = fv6Var2.j(i2);
                        ArrayList arrayList3 = (ArrayList) fv6Var2.n(i2);
                        if (z && vh7Var != null && vh7Var.K1 == kq7Var.currentAccount && vh7.E0(vh7Var.k) == j2 && arrayList3.contains(Integer.valueOf(vh7Var.i1()))) {
                            int i1 = vh7Var.i1();
                            arrayList3.remove(Integer.valueOf(i1));
                            vh7Var.I0 = true;
                            long T = kq7Var.T(i1, j2);
                            arrayList = arrayList3;
                            kq7 kq7Var2 = kq7Var;
                            c = c2;
                            kq7Var = kq7Var2;
                            SecretMediaViewer.d().r1 = new c60(kq7Var2, T, j2, i1, (byte) 4);
                            e38 notificationCenter = kq7Var.getNotificationCenter();
                            Object[] objArr = new Object[1];
                            objArr[c] = vh7Var.k;
                            notificationCenter.k(51, objArr);
                        } else {
                            c = c2;
                            arrayList = arrayList3;
                        }
                        if (!arrayList.isEmpty()) {
                            at7 messagesStorage = kq7Var.getMessagesStorage();
                            messagesStorage.a.b(new hs7(messagesStorage, arrayList, j2, (byte) 1));
                        }
                        i2++;
                        c2 = c;
                    }
                }
                Utilities.d.b(new ep7(kq7Var, fv6Var, fv6Var2, (byte) 3));
                return;
            case 1:
                kq7 kq7Var3 = this.b;
                fv6 fv6Var3 = this.c;
                fv6 fv6Var4 = this.d;
                kq7Var3.c0 = fv6Var3;
                kq7Var3.d0 = fv6Var4;
                return;
            case 2:
                kq7 kq7Var4 = this.b;
                fv6 fv6Var5 = this.c;
                fv6 fv6Var6 = this.d;
                kq7Var4.R1 = true;
                at7 messagesStorage2 = kq7Var4.getMessagesStorage();
                messagesStorage2.a.b(new rn7(messagesStorage2, fv6Var5, fv6Var6, (byte) 6));
                return;
            default:
                kq7 kq7Var5 = this.b;
                Utilities.d.b(new ep7(kq7Var5, this.c, this.d, (byte) 2));
                kq7Var5.S1 = 0;
                kq7Var5.T1 = null;
                kq7Var5.U1 = null;
                return;
        }
    }
}
