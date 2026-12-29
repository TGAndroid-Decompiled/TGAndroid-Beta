package defpackage;

import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.ui.SecretMediaViewer;
public final class gj7 implements Runnable {
    public final byte a;
    public final mk7 b;
    public final sp6 c;
    public final sp6 d;

    public gj7(mk7 mk7Var, sp6 sp6Var, sp6 sp6Var2, byte b) {
        this.a = b;
        this.b = mk7Var;
        this.c = sp6Var;
        this.d = sp6Var2;
    }

    @Override
    public final void run() {
        boolean z;
        char c;
        ArrayList arrayList;
        boolean z2;
        dc7 dc7Var = null;
        char c2 = 0;
        switch (this.a) {
            case 0:
                mk7 mk7Var = this.b;
                sp6 sp6Var = this.c;
                sp6 sp6Var2 = this.d;
                if (sp6Var != null) {
                    int i = 0;
                    for (int m = sp6Var.m(); i < m; m = m) {
                        ArrayList arrayList2 = (ArrayList) sp6Var.n(i);
                        long j = sp6Var.j(i);
                        if (!arrayList2.isEmpty() && ((Integer) arrayList2.get(0)).intValue() > 0) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        mk7Var.Y(arrayList2, null, null, j, true, 0, z2, 0L, null, 0);
                        i++;
                    }
                }
                if (sp6Var2 != null) {
                    if (SecretMediaViewer.e() && SecretMediaViewer.d().s) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z) {
                        dc7Var = SecretMediaViewer.d().j0;
                    }
                    int m2 = sp6Var2.m();
                    int i2 = 0;
                    while (i2 < m2) {
                        long j2 = sp6Var2.j(i2);
                        ArrayList arrayList3 = (ArrayList) sp6Var2.n(i2);
                        if (z && dc7Var != null && dc7Var.K1 == mk7Var.currentAccount && dc7.E0(dc7Var.k) == j2 && arrayList3.contains(Integer.valueOf(dc7Var.j1()))) {
                            int j1 = dc7Var.j1();
                            arrayList3.remove(Integer.valueOf(j1));
                            dc7Var.I0 = true;
                            long T = mk7Var.T(j1, j2);
                            arrayList = arrayList3;
                            mk7 mk7Var2 = mk7Var;
                            c = c2;
                            mk7Var = mk7Var2;
                            SecretMediaViewer.d().r1 = new n50(mk7Var2, T, j2, j1, (byte) 4);
                            ex7 notificationCenter = mk7Var.getNotificationCenter();
                            Object[] objArr = new Object[1];
                            objArr[c] = dc7Var.k;
                            notificationCenter.k(51, objArr);
                        } else {
                            c = c2;
                            arrayList = arrayList3;
                        }
                        if (!arrayList.isEmpty()) {
                            cn7 messagesStorage = mk7Var.getMessagesStorage();
                            messagesStorage.a.b(new im7(messagesStorage, arrayList, j2, (byte) 1));
                        }
                        i2++;
                        c2 = c;
                    }
                }
                Utilities.d.b(new gj7(mk7Var, sp6Var, sp6Var2, (byte) 3));
                return;
            case 1:
                mk7 mk7Var3 = this.b;
                sp6 sp6Var3 = this.c;
                sp6 sp6Var4 = this.d;
                mk7Var3.c0 = sp6Var3;
                mk7Var3.d0 = sp6Var4;
                return;
            case 2:
                mk7 mk7Var4 = this.b;
                sp6 sp6Var5 = this.c;
                sp6 sp6Var6 = this.d;
                mk7Var4.R1 = true;
                cn7 messagesStorage2 = mk7Var4.getMessagesStorage();
                messagesStorage2.a.b(new kh7(messagesStorage2, sp6Var5, sp6Var6, (byte) 7));
                return;
            default:
                mk7 mk7Var5 = this.b;
                Utilities.d.b(new gj7(mk7Var5, this.c, this.d, (byte) 2));
                mk7Var5.S1 = 0;
                mk7Var5.T1 = null;
                mk7Var5.U1 = null;
                return;
        }
    }
}
