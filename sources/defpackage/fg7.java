package defpackage;

import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.ui.SecretMediaViewer;
public final class fg7 implements Runnable {
    public final byte a;
    public final kh7 b;
    public final lm6 c;
    public final lm6 d;

    public fg7(kh7 kh7Var, lm6 lm6Var, lm6 lm6Var2, byte b) {
        this.a = b;
        this.b = kh7Var;
        this.c = lm6Var;
        this.d = lm6Var2;
    }

    @Override
    public final void run() {
        boolean z;
        char c;
        ArrayList arrayList;
        boolean z2;
        e97 e97Var = null;
        char c2 = 0;
        switch (this.a) {
            case 0:
                kh7 kh7Var = this.b;
                lm6 lm6Var = this.c;
                lm6 lm6Var2 = this.d;
                if (lm6Var != null) {
                    int i = 0;
                    for (int m = lm6Var.m(); i < m; m = m) {
                        ArrayList arrayList2 = (ArrayList) lm6Var.n(i);
                        long j = lm6Var.j(i);
                        if (!arrayList2.isEmpty() && ((Integer) arrayList2.get(0)).intValue() > 0) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        kh7Var.Y(arrayList2, null, null, j, true, 0, z2, 0L, null, 0);
                        i++;
                    }
                }
                if (lm6Var2 != null) {
                    if (SecretMediaViewer.e() && SecretMediaViewer.d().s) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z) {
                        e97Var = SecretMediaViewer.d().g0;
                    }
                    int m2 = lm6Var2.m();
                    int i2 = 0;
                    while (i2 < m2) {
                        long j2 = lm6Var2.j(i2);
                        ArrayList arrayList3 = (ArrayList) lm6Var2.n(i2);
                        if (z && e97Var != null && e97Var.K1 == kh7Var.currentAccount && e97.B0(e97Var.k) == j2 && arrayList3.contains(Integer.valueOf(e97Var.f1()))) {
                            int f1 = e97Var.f1();
                            arrayList3.remove(Integer.valueOf(f1));
                            e97Var.I0 = true;
                            long T = kh7Var.T(f1, j2);
                            arrayList = arrayList3;
                            kh7 kh7Var2 = kh7Var;
                            c = c2;
                            kh7Var = kh7Var2;
                            SecretMediaViewer.d().o1 = new j40(kh7Var2, T, j2, f1, (byte) 4);
                            rt7 notificationCenter = kh7Var.getNotificationCenter();
                            Object[] objArr = new Object[1];
                            objArr[c] = e97Var.k;
                            notificationCenter.k(51, objArr);
                        } else {
                            c = c2;
                            arrayList = arrayList3;
                        }
                        if (!arrayList.isEmpty()) {
                            ak7 messagesStorage = kh7Var.getMessagesStorage();
                            messagesStorage.a.b(new hj7(messagesStorage, arrayList, j2, (byte) 2));
                        }
                        i2++;
                        c2 = c;
                    }
                }
                Utilities.d.b(new fg7(kh7Var, lm6Var, lm6Var2, (byte) 3));
                return;
            case 1:
                kh7 kh7Var3 = this.b;
                lm6 lm6Var3 = this.c;
                lm6 lm6Var4 = this.d;
                kh7Var3.Z = lm6Var3;
                kh7Var3.a0 = lm6Var4;
                return;
            case 2:
                kh7 kh7Var4 = this.b;
                lm6 lm6Var5 = this.c;
                lm6 lm6Var6 = this.d;
                kh7Var4.O1 = true;
                ak7 messagesStorage2 = kh7Var4.getMessagesStorage();
                messagesStorage2.a.b(new wh7(messagesStorage2, lm6Var5, lm6Var6, (byte) 1));
                return;
            default:
                kh7 kh7Var5 = this.b;
                Utilities.d.b(new fg7(kh7Var5, this.c, this.d, (byte) 2));
                kh7Var5.P1 = 0;
                kh7Var5.Q1 = null;
                kh7Var5.R1 = null;
                return;
        }
    }
}
