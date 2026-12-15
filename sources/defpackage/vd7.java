package defpackage;

import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.ui.SecretMediaViewer;
public final class vd7 implements Runnable {
    public final byte a;
    public final oj7 b;
    public final wo6 c;
    public final wo6 d;

    public vd7(oj7 oj7Var, wo6 wo6Var, wo6 wo6Var2, byte b) {
        this.a = b;
        this.b = oj7Var;
        this.c = wo6Var;
        this.d = wo6Var2;
    }

    @Override
    public final void run() {
        boolean z;
        char c;
        ArrayList arrayList;
        boolean z2;
        db7 db7Var = null;
        char c2 = 0;
        switch (this.a) {
            case 0:
                oj7 oj7Var = this.b;
                wo6 wo6Var = this.c;
                wo6 wo6Var2 = this.d;
                if (wo6Var != null) {
                    int m = wo6Var.m();
                    for (int i = 0; i < m; i++) {
                        ArrayList arrayList2 = (ArrayList) wo6Var.n(i);
                        long j = wo6Var.j(i);
                        if (!arrayList2.isEmpty() && ((Integer) arrayList2.get(0)).intValue() > 0) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        oj7Var.Y(arrayList2, null, null, j, true, 0, z2, 0L, null, 0);
                    }
                }
                if (wo6Var2 != null) {
                    if (SecretMediaViewer.e() && SecretMediaViewer.d().s) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z) {
                        db7Var = SecretMediaViewer.d().g0;
                    }
                    int m2 = wo6Var2.m();
                    int i2 = 0;
                    while (i2 < m2) {
                        long j2 = wo6Var2.j(i2);
                        ArrayList arrayList3 = (ArrayList) wo6Var2.n(i2);
                        if (z && db7Var != null && db7Var.K1 == oj7Var.currentAccount && db7.B0(db7Var.k) == j2 && arrayList3.contains(Integer.valueOf(db7Var.f1()))) {
                            int f1 = db7Var.f1();
                            arrayList3.remove(Integer.valueOf(f1));
                            db7Var.I0 = true;
                            long T = oj7Var.T(f1, j2);
                            arrayList = arrayList3;
                            oj7 oj7Var2 = oj7Var;
                            c = c2;
                            oj7Var = oj7Var2;
                            SecretMediaViewer.d().o1 = new u40(oj7Var2, T, j2, f1, (byte) 4);
                            uv7 notificationCenter = oj7Var.getNotificationCenter();
                            Object[] objArr = new Object[1];
                            objArr[c] = db7Var.k;
                            notificationCenter.k(51, objArr);
                        } else {
                            c = c2;
                            arrayList = arrayList3;
                        }
                        if (!arrayList.isEmpty()) {
                            cm7 messagesStorage = oj7Var.getMessagesStorage();
                            messagesStorage.a.b(new kl7(messagesStorage, arrayList, j2, (byte) 1));
                        }
                        i2++;
                        c2 = c;
                    }
                }
                Utilities.d.b(new vd7(oj7Var, wo6Var, wo6Var2, (byte) 3));
                return;
            case 1:
                oj7 oj7Var3 = this.b;
                wo6 wo6Var3 = this.c;
                wo6 wo6Var4 = this.d;
                oj7Var3.Z = wo6Var3;
                oj7Var3.a0 = wo6Var4;
                return;
            case 2:
                oj7 oj7Var4 = this.b;
                wo6 wo6Var5 = this.c;
                wo6 wo6Var6 = this.d;
                oj7Var4.O1 = true;
                cm7 messagesStorage2 = oj7Var4.getMessagesStorage();
                messagesStorage2.a.b(new ij7(messagesStorage2, wo6Var5, wo6Var6, (byte) 2));
                return;
            default:
                oj7 oj7Var5 = this.b;
                Utilities.d.b(new vd7(oj7Var5, this.c, this.d, (byte) 2));
                oj7Var5.P1 = 0;
                oj7Var5.Q1 = null;
                oj7Var5.R1 = null;
                return;
        }
    }
}
