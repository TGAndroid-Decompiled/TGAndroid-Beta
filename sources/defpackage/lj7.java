package defpackage;

import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.ui.SecretMediaViewer;
public final class lj7 implements Runnable {
    public final byte a;
    public final ep7 b;
    public final cu6 c;
    public final cu6 d;

    public lj7(ep7 ep7Var, cu6 cu6Var, cu6 cu6Var2, byte b) {
        this.a = b;
        this.b = ep7Var;
        this.c = cu6Var;
        this.d = cu6Var2;
    }

    @Override
    public final void run() {
        boolean z;
        char c;
        int i;
        ArrayList arrayList;
        boolean z2;
        ug7 ug7Var = null;
        char c2 = 0;
        switch (this.a) {
            case 0:
                ep7 ep7Var = this.b;
                cu6 cu6Var = this.c;
                cu6 cu6Var2 = this.d;
                if (cu6Var != null) {
                    int i2 = 0;
                    for (int m = cu6Var.m(); i2 < m; m = m) {
                        ArrayList arrayList2 = (ArrayList) cu6Var.n(i2);
                        long j = cu6Var.j(i2);
                        if (!arrayList2.isEmpty() && ((Integer) arrayList2.get(0)).intValue() > 0) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        ep7Var.Y(arrayList2, null, null, j, true, 0, z2, 0L, null, 0);
                        i2++;
                    }
                }
                if (cu6Var2 != null) {
                    if (SecretMediaViewer.e() && SecretMediaViewer.d().s) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z) {
                        ug7Var = SecretMediaViewer.d().j0;
                    }
                    int m2 = cu6Var2.m();
                    int i3 = 0;
                    while (i3 < m2) {
                        long j2 = cu6Var2.j(i3);
                        ArrayList arrayList3 = (ArrayList) cu6Var2.n(i3);
                        if (z && ug7Var != null && ug7Var.K1 == ep7Var.currentAccount && ug7.B0(ug7Var.k) == j2 && arrayList3.contains(Integer.valueOf(ug7Var.f1()))) {
                            int f1 = ug7Var.f1();
                            arrayList3.remove(Integer.valueOf(f1));
                            ug7Var.I0 = true;
                            long T = ep7Var.T(f1, j2);
                            c = c2;
                            i = i3;
                            ep7 ep7Var2 = ep7Var;
                            arrayList = arrayList3;
                            ep7Var = ep7Var2;
                            SecretMediaViewer.d().r1 = new e50(ep7Var2, T, j2, f1, (byte) 4);
                            v18 notificationCenter = ep7Var.getNotificationCenter();
                            Object[] objArr = new Object[1];
                            objArr[c] = ug7Var.k;
                            notificationCenter.k(51, objArr);
                        } else {
                            c = c2;
                            i = i3;
                            arrayList = arrayList3;
                        }
                        if (!arrayList.isEmpty()) {
                            sr7 messagesStorage = ep7Var.getMessagesStorage();
                            messagesStorage.a.b(new ar7(messagesStorage, arrayList, j2, (byte) 1));
                        }
                        i3 = i + 1;
                        c2 = c;
                    }
                }
                Utilities.d.b(new lj7(ep7Var, cu6Var, cu6Var2, (byte) 3));
                return;
            case 1:
                ep7 ep7Var3 = this.b;
                cu6 cu6Var3 = this.c;
                cu6 cu6Var4 = this.d;
                ep7Var3.c0 = cu6Var3;
                ep7Var3.d0 = cu6Var4;
                return;
            case 2:
                ep7 ep7Var4 = this.b;
                cu6 cu6Var5 = this.c;
                cu6 cu6Var6 = this.d;
                ep7Var4.R1 = true;
                sr7 messagesStorage2 = ep7Var4.getMessagesStorage();
                messagesStorage2.a.b(new ln7(messagesStorage2, cu6Var5, cu6Var6, (byte) 3));
                return;
            default:
                ep7 ep7Var5 = this.b;
                Utilities.d.b(new lj7(ep7Var5, this.c, this.d, (byte) 2));
                ep7Var5.S1 = 0;
                ep7Var5.T1 = null;
                ep7Var5.U1 = null;
                return;
        }
    }
}
