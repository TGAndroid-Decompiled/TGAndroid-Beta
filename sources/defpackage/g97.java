package defpackage;

import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.ui.SecretMediaViewer;
public final class g97 implements Runnable {
    public final byte a;
    public final ye7 b;
    public final zj6 c;
    public final zj6 d;

    public g97(ye7 ye7Var, zj6 zj6Var, zj6 zj6Var2, byte b) {
        this.a = b;
        this.b = ye7Var;
        this.c = zj6Var;
        this.d = zj6Var2;
    }

    @Override
    public final void run() {
        boolean z;
        char c;
        ArrayList arrayList;
        boolean z2;
        s67 s67Var = null;
        char c2 = 0;
        switch (this.a) {
            case 0:
                ye7 ye7Var = this.b;
                zj6 zj6Var = this.c;
                zj6 zj6Var2 = this.d;
                if (zj6Var != null) {
                    int i = 0;
                    for (int m = zj6Var.m(); i < m; m = m) {
                        ArrayList arrayList2 = (ArrayList) zj6Var.n(i);
                        long j = zj6Var.j(i);
                        if (!arrayList2.isEmpty() && ((Integer) arrayList2.get(0)).intValue() > 0) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        ye7Var.Y(arrayList2, null, null, j, true, 0, z2, 0L, null, 0);
                        i++;
                    }
                }
                if (zj6Var2 != null) {
                    if (SecretMediaViewer.e() && SecretMediaViewer.d().s) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z) {
                        s67Var = SecretMediaViewer.d().g0;
                    }
                    int m2 = zj6Var2.m();
                    int i2 = 0;
                    while (i2 < m2) {
                        long j2 = zj6Var2.j(i2);
                        ArrayList arrayList3 = (ArrayList) zj6Var2.n(i2);
                        if (z && s67Var != null && s67Var.K1 == ye7Var.currentAccount && s67.B0(s67Var.k) == j2 && arrayList3.contains(Integer.valueOf(s67Var.e1()))) {
                            int e1 = s67Var.e1();
                            arrayList3.remove(Integer.valueOf(e1));
                            s67Var.I0 = true;
                            long T = ye7Var.T(e1, j2);
                            arrayList = arrayList3;
                            ye7 ye7Var2 = ye7Var;
                            c = c2;
                            ye7Var = ye7Var2;
                            SecretMediaViewer.d().o1 = new l40(ye7Var2, T, j2, e1, (byte) 4);
                            op7 notificationCenter = ye7Var.getNotificationCenter();
                            Object[] objArr = new Object[1];
                            objArr[c] = s67Var.k;
                            notificationCenter.k(49, objArr);
                        } else {
                            c = c2;
                            arrayList = arrayList3;
                        }
                        if (!arrayList.isEmpty()) {
                            nh7 messagesStorage = ye7Var.getMessagesStorage();
                            messagesStorage.a.c(new wg7(messagesStorage, arrayList, j2, (byte) 2));
                        }
                        i2++;
                        c2 = c;
                    }
                }
                Utilities.d.c(new g97(ye7Var, zj6Var, zj6Var2, (byte) 3));
                return;
            case 1:
                ye7 ye7Var3 = this.b;
                zj6 zj6Var3 = this.c;
                zj6 zj6Var4 = this.d;
                ye7Var3.X = zj6Var3;
                ye7Var3.Y = zj6Var4;
                return;
            case 2:
                ye7 ye7Var4 = this.b;
                zj6 zj6Var5 = this.c;
                zj6 zj6Var6 = this.d;
                ye7Var4.M1 = true;
                nh7 messagesStorage2 = ye7Var4.getMessagesStorage();
                messagesStorage2.a.c(new kf7(messagesStorage2, zj6Var5, zj6Var6, (byte) 1));
                return;
            default:
                ye7 ye7Var5 = this.b;
                Utilities.d.c(new g97(ye7Var5, this.c, this.d, (byte) 2));
                ye7Var5.N1 = 0;
                ye7Var5.O1 = null;
                ye7Var5.P1 = null;
                return;
        }
    }
}
