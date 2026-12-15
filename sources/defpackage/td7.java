package defpackage;

import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.ui.SecretMediaViewer;
public final class td7 implements Runnable {
    public final byte a;
    public final mj7 b;
    public final uo6 c;
    public final uo6 d;

    public td7(mj7 mj7Var, uo6 uo6Var, uo6 uo6Var2, byte b) {
        this.a = b;
        this.b = mj7Var;
        this.c = uo6Var;
        this.d = uo6Var2;
    }

    @Override
    public final void run() {
        boolean z;
        char c;
        ArrayList arrayList;
        boolean z2;
        bb7 bb7Var = null;
        char c2 = 0;
        switch (this.a) {
            case 0:
                mj7 mj7Var = this.b;
                uo6 uo6Var = this.c;
                uo6 uo6Var2 = this.d;
                if (uo6Var != null) {
                    int m = uo6Var.m();
                    for (int i = 0; i < m; i++) {
                        ArrayList arrayList2 = (ArrayList) uo6Var.n(i);
                        long j = uo6Var.j(i);
                        if (!arrayList2.isEmpty() && ((Integer) arrayList2.get(0)).intValue() > 0) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        mj7Var.Y(arrayList2, null, null, j, true, 0, z2, 0L, null, 0);
                    }
                }
                if (uo6Var2 != null) {
                    if (SecretMediaViewer.e() && SecretMediaViewer.d().s) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z) {
                        bb7Var = SecretMediaViewer.d().g0;
                    }
                    int m2 = uo6Var2.m();
                    int i2 = 0;
                    while (i2 < m2) {
                        long j2 = uo6Var2.j(i2);
                        ArrayList arrayList3 = (ArrayList) uo6Var2.n(i2);
                        if (z && bb7Var != null && bb7Var.K1 == mj7Var.currentAccount && bb7.B0(bb7Var.k) == j2 && arrayList3.contains(Integer.valueOf(bb7Var.f1()))) {
                            int f1 = bb7Var.f1();
                            arrayList3.remove(Integer.valueOf(f1));
                            bb7Var.I0 = true;
                            long T = mj7Var.T(f1, j2);
                            arrayList = arrayList3;
                            mj7 mj7Var2 = mj7Var;
                            c = c2;
                            mj7Var = mj7Var2;
                            SecretMediaViewer.d().o1 = new u40(mj7Var2, T, j2, f1, (byte) 4);
                            sv7 notificationCenter = mj7Var.getNotificationCenter();
                            Object[] objArr = new Object[1];
                            objArr[c] = bb7Var.k;
                            notificationCenter.k(51, objArr);
                        } else {
                            c = c2;
                            arrayList = arrayList3;
                        }
                        if (!arrayList.isEmpty()) {
                            am7 messagesStorage = mj7Var.getMessagesStorage();
                            messagesStorage.a.b(new il7(messagesStorage, arrayList, j2, (byte) 1));
                        }
                        i2++;
                        c2 = c;
                    }
                }
                Utilities.d.b(new td7(mj7Var, uo6Var, uo6Var2, (byte) 3));
                return;
            case 1:
                mj7 mj7Var3 = this.b;
                uo6 uo6Var3 = this.c;
                uo6 uo6Var4 = this.d;
                mj7Var3.Z = uo6Var3;
                mj7Var3.a0 = uo6Var4;
                return;
            case 2:
                mj7 mj7Var4 = this.b;
                uo6 uo6Var5 = this.c;
                uo6 uo6Var6 = this.d;
                mj7Var4.O1 = true;
                am7 messagesStorage2 = mj7Var4.getMessagesStorage();
                messagesStorage2.a.b(new gj7(messagesStorage2, uo6Var5, uo6Var6, (byte) 2));
                return;
            default:
                mj7 mj7Var5 = this.b;
                Utilities.d.b(new td7(mj7Var5, this.c, this.d, (byte) 2));
                mj7Var5.P1 = 0;
                mj7Var5.Q1 = null;
                mj7Var5.R1 = null;
                return;
        }
    }
}
