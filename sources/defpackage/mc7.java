package defpackage;

import java.util.ArrayList;
public final class mc7 implements Runnable {
    public final byte a = 2;
    public final qh7 b;
    public final ArrayList c;
    public final long d;
    public final long e;

    public mc7(qh7 qh7Var, long j, long j2, ArrayList arrayList) {
        this.b = qh7Var;
        this.d = j;
        this.e = j2;
        this.c = arrayList;
    }

    @Override
    public final void run() {
        byte b = this.a;
        qh7 qh7Var = this.b;
        switch (b) {
            case 0:
                long j = this.d;
                ArrayList arrayList = this.c;
                qh7Var.getMessagesStorage().U1(j, -j, arrayList, qh7Var.getMessagesStorage().Q0(j, arrayList, false, true, 5, (int) this.e));
                return;
            case 1:
                qh7 qh7Var2 = this.b;
                ArrayList arrayList2 = this.c;
                long j2 = this.d;
                ul.e3(new lc7(qh7Var2, arrayList2, j2, (byte) 1));
                gk7 messagesStorage = qh7Var2.getMessagesStorage();
                long j3 = this.e;
                messagesStorage.F(arrayList2, j3);
                qh7Var2.getMessagesStorage().U1(j3, j2, arrayList2, qh7Var2.getMessagesStorage().Q0(j3, arrayList2, false, true, 0, 0));
                return;
            default:
                l6c l6cVar = qh7Var.getMessagesController().j4;
                long j4 = this.d;
                long j5 = this.e;
                l6cVar.B(0, j4, j5, false);
                qh7Var.getMessagesStorage().k2(0, j4, j5, false);
                qh7Var.getNotificationCenter().k(308, Long.valueOf(j4), Long.valueOf(j5), 0, this.c);
                return;
        }
    }

    public mc7(qh7 qh7Var, long j, ArrayList arrayList, long j2) {
        this.b = qh7Var;
        this.d = j;
        this.c = arrayList;
        this.e = j2;
    }

    public mc7(qh7 qh7Var, ArrayList arrayList, long j, long j2) {
        this.b = qh7Var;
        this.c = arrayList;
        this.d = j;
        this.e = j2;
    }
}
