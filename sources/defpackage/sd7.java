package defpackage;

import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.ui.SecretMediaViewer;
public final class sd7 implements Runnable {
    public final byte a;
    public final lj7 b;
    public final to6 c;
    public final to6 d;

    public sd7(lj7 lj7Var, to6 to6Var, to6 to6Var2, byte b) {
        this.a = b;
        this.b = lj7Var;
        this.c = to6Var;
        this.d = to6Var2;
    }

    @Override
    public final void run() {
        boolean z;
        char c;
        ArrayList arrayList;
        boolean z2;
        ab7 ab7Var = null;
        char c2 = 0;
        switch (this.a) {
            case 0:
                lj7 lj7Var = this.b;
                to6 to6Var = this.c;
                to6 to6Var2 = this.d;
                if (to6Var != null) {
                    int m = to6Var.m();
                    for (int i = 0; i < m; i++) {
                        ArrayList arrayList2 = (ArrayList) to6Var.n(i);
                        long j = to6Var.j(i);
                        if (!arrayList2.isEmpty() && ((Integer) arrayList2.get(0)).intValue() > 0) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        lj7Var.Y(arrayList2, null, null, j, true, 0, z2, 0L, null, 0);
                    }
                }
                if (to6Var2 != null) {
                    if (SecretMediaViewer.e() && SecretMediaViewer.d().s) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z) {
                        ab7Var = SecretMediaViewer.d().g0;
                    }
                    int m2 = to6Var2.m();
                    int i2 = 0;
                    while (i2 < m2) {
                        long j2 = to6Var2.j(i2);
                        ArrayList arrayList3 = (ArrayList) to6Var2.n(i2);
                        if (z && ab7Var != null && ab7Var.K1 == lj7Var.currentAccount && ab7.B0(ab7Var.k) == j2 && arrayList3.contains(Integer.valueOf(ab7Var.f1()))) {
                            int f1 = ab7Var.f1();
                            arrayList3.remove(Integer.valueOf(f1));
                            ab7Var.I0 = true;
                            long T = lj7Var.T(f1, j2);
                            arrayList = arrayList3;
                            lj7 lj7Var2 = lj7Var;
                            c = c2;
                            lj7Var = lj7Var2;
                            SecretMediaViewer.d().o1 = new u40(lj7Var2, T, j2, f1, (byte) 4);
                            rv7 notificationCenter = lj7Var.getNotificationCenter();
                            Object[] objArr = new Object[1];
                            objArr[c] = ab7Var.k;
                            notificationCenter.k(51, objArr);
                        } else {
                            c = c2;
                            arrayList = arrayList3;
                        }
                        if (!arrayList.isEmpty()) {
                            zl7 messagesStorage = lj7Var.getMessagesStorage();
                            messagesStorage.a.b(new hl7(messagesStorage, arrayList, j2, (byte) 1));
                        }
                        i2++;
                        c2 = c;
                    }
                }
                Utilities.d.b(new sd7(lj7Var, to6Var, to6Var2, (byte) 3));
                return;
            case 1:
                lj7 lj7Var3 = this.b;
                to6 to6Var3 = this.c;
                to6 to6Var4 = this.d;
                lj7Var3.Z = to6Var3;
                lj7Var3.a0 = to6Var4;
                return;
            case 2:
                lj7 lj7Var4 = this.b;
                to6 to6Var5 = this.c;
                to6 to6Var6 = this.d;
                lj7Var4.O1 = true;
                zl7 messagesStorage2 = lj7Var4.getMessagesStorage();
                messagesStorage2.a.b(new fj7(messagesStorage2, to6Var5, to6Var6, (byte) 2));
                return;
            default:
                lj7 lj7Var5 = this.b;
                Utilities.d.b(new sd7(lj7Var5, this.c, this.d, (byte) 2));
                lj7Var5.P1 = 0;
                lj7Var5.Q1 = null;
                lj7Var5.R1 = null;
                return;
        }
    }
}
