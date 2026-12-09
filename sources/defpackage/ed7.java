package defpackage;

import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.ui.SecretMediaViewer;
public final class ed7 implements Runnable {
    public final byte a;
    public final xi7 b;
    public final wn6 c;
    public final wn6 d;

    public ed7(xi7 xi7Var, wn6 wn6Var, wn6 wn6Var2, byte b) {
        this.a = b;
        this.b = xi7Var;
        this.c = wn6Var;
        this.d = wn6Var2;
    }

    @Override
    public final void run() {
        boolean z;
        char c;
        ArrayList arrayList;
        boolean z2;
        pa7 pa7Var = null;
        char c2 = 0;
        switch (this.a) {
            case 0:
                xi7 xi7Var = this.b;
                wn6 wn6Var = this.c;
                wn6 wn6Var2 = this.d;
                if (wn6Var != null) {
                    int i = 0;
                    for (int m = wn6Var.m(); i < m; m = m) {
                        ArrayList arrayList2 = (ArrayList) wn6Var.n(i);
                        long j = wn6Var.j(i);
                        if (!arrayList2.isEmpty() && ((Integer) arrayList2.get(0)).intValue() > 0) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        xi7Var.Y(arrayList2, null, null, j, true, 0, z2, 0L, null, 0);
                        i++;
                    }
                }
                if (wn6Var2 != null) {
                    if (SecretMediaViewer.e() && SecretMediaViewer.d().s) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z) {
                        pa7Var = SecretMediaViewer.d().g0;
                    }
                    int m2 = wn6Var2.m();
                    int i2 = 0;
                    while (i2 < m2) {
                        long j2 = wn6Var2.j(i2);
                        ArrayList arrayList3 = (ArrayList) wn6Var2.n(i2);
                        if (z && pa7Var != null && pa7Var.K1 == xi7Var.currentAccount && pa7.B0(pa7Var.k) == j2 && arrayList3.contains(Integer.valueOf(pa7Var.f1()))) {
                            int f1 = pa7Var.f1();
                            arrayList3.remove(Integer.valueOf(f1));
                            pa7Var.I0 = true;
                            long T = xi7Var.T(f1, j2);
                            arrayList = arrayList3;
                            xi7 xi7Var2 = xi7Var;
                            c = c2;
                            xi7Var = xi7Var2;
                            SecretMediaViewer.d().o1 = new t40(xi7Var2, T, j2, f1, (byte) 4);
                            dv7 notificationCenter = xi7Var.getNotificationCenter();
                            Object[] objArr = new Object[1];
                            objArr[c] = pa7Var.k;
                            notificationCenter.k(51, objArr);
                        } else {
                            c = c2;
                            arrayList = arrayList3;
                        }
                        if (!arrayList.isEmpty()) {
                            ml7 messagesStorage = xi7Var.getMessagesStorage();
                            messagesStorage.a.b(new uk7(messagesStorage, arrayList, j2, (byte) 2));
                        }
                        i2++;
                        c2 = c;
                    }
                }
                Utilities.d.b(new ed7(xi7Var, wn6Var, wn6Var2, (byte) 3));
                return;
            case 1:
                xi7 xi7Var3 = this.b;
                wn6 wn6Var3 = this.c;
                wn6 wn6Var4 = this.d;
                xi7Var3.Z = wn6Var3;
                xi7Var3.a0 = wn6Var4;
                return;
            case 2:
                xi7 xi7Var4 = this.b;
                wn6 wn6Var5 = this.c;
                wn6 wn6Var6 = this.d;
                xi7Var4.O1 = true;
                ml7 messagesStorage2 = xi7Var4.getMessagesStorage();
                messagesStorage2.a.b(new sj7(messagesStorage2, wn6Var5, wn6Var6, (byte) 0));
                return;
            default:
                xi7 xi7Var5 = this.b;
                Utilities.d.b(new ed7(xi7Var5, this.c, this.d, (byte) 2));
                xi7Var5.P1 = 0;
                xi7Var5.Q1 = null;
                xi7Var5.R1 = null;
                return;
        }
    }
}
