package defpackage;

import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.ui.SecretMediaViewer;
public final class na7 implements Runnable {
    public final byte a;
    public final fg7 b;
    public final gl6 c;
    public final gl6 d;

    public na7(fg7 fg7Var, gl6 gl6Var, gl6 gl6Var2, byte b) {
        this.a = b;
        this.b = fg7Var;
        this.c = gl6Var;
        this.d = gl6Var2;
    }

    @Override
    public final void run() {
        boolean z;
        char c;
        ArrayList arrayList;
        boolean z2;
        a87 a87Var = null;
        char c2 = 0;
        switch (this.a) {
            case 0:
                fg7 fg7Var = this.b;
                gl6 gl6Var = this.c;
                gl6 gl6Var2 = this.d;
                if (gl6Var != null) {
                    int i = 0;
                    for (int m = gl6Var.m(); i < m; m = m) {
                        ArrayList arrayList2 = (ArrayList) gl6Var.n(i);
                        long j = gl6Var.j(i);
                        if (!arrayList2.isEmpty() && ((Integer) arrayList2.get(0)).intValue() > 0) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        fg7Var.Y(arrayList2, null, null, j, true, 0, z2, 0L, null, 0);
                        i++;
                    }
                }
                if (gl6Var2 != null) {
                    if (SecretMediaViewer.e() && SecretMediaViewer.d().s) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z) {
                        a87Var = SecretMediaViewer.d().g0;
                    }
                    int m2 = gl6Var2.m();
                    int i2 = 0;
                    while (i2 < m2) {
                        long j2 = gl6Var2.j(i2);
                        ArrayList arrayList3 = (ArrayList) gl6Var2.n(i2);
                        if (z && a87Var != null && a87Var.K1 == fg7Var.currentAccount && a87.B0(a87Var.k) == j2 && arrayList3.contains(Integer.valueOf(a87Var.e1()))) {
                            int e1 = a87Var.e1();
                            arrayList3.remove(Integer.valueOf(e1));
                            a87Var.I0 = true;
                            long T = fg7Var.T(e1, j2);
                            arrayList = arrayList3;
                            fg7 fg7Var2 = fg7Var;
                            c = c2;
                            fg7Var = fg7Var2;
                            SecretMediaViewer.d().o1 = new v30(fg7Var2, T, j2, e1, (byte) 4);
                            nr7 notificationCenter = fg7Var.getNotificationCenter();
                            Object[] objArr = new Object[1];
                            objArr[c] = a87Var.k;
                            notificationCenter.k(49, objArr);
                        } else {
                            c = c2;
                            arrayList = arrayList3;
                        }
                        if (!arrayList.isEmpty()) {
                            vi7 messagesStorage = fg7Var.getMessagesStorage();
                            messagesStorage.a.c(new ei7(messagesStorage, arrayList, j2, (byte) 2));
                        }
                        i2++;
                        c2 = c;
                    }
                }
                Utilities.d.c(new na7(fg7Var, gl6Var, gl6Var2, (byte) 3));
                return;
            case 1:
                fg7 fg7Var3 = this.b;
                gl6 gl6Var3 = this.c;
                gl6 gl6Var4 = this.d;
                fg7Var3.X = gl6Var3;
                fg7Var3.Y = gl6Var4;
                return;
            case 2:
                fg7 fg7Var4 = this.b;
                gl6 gl6Var5 = this.c;
                gl6 gl6Var6 = this.d;
                fg7Var4.M1 = true;
                vi7 messagesStorage2 = fg7Var4.getMessagesStorage();
                messagesStorage2.a.c(new zg7(messagesStorage2, gl6Var5, gl6Var6, (byte) 0));
                return;
            default:
                fg7 fg7Var5 = this.b;
                Utilities.d.c(new na7(fg7Var5, this.c, this.d, (byte) 2));
                fg7Var5.N1 = 0;
                fg7Var5.O1 = null;
                fg7Var5.P1 = null;
                return;
        }
    }
}
