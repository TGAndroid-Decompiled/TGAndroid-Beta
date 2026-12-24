package defpackage;

import java.util.ArrayList;
public final class kl7 implements Runnable {
    public final byte a = 2;
    public final pq7 b;
    public final ArrayList c;
    public final long d;
    public final long e;

    public kl7(pq7 pq7Var, long j, long j2, ArrayList arrayList) {
        this.b = pq7Var;
        this.d = j;
        this.e = j2;
        this.c = arrayList;
    }

    @Override
    public final void run() {
        byte b = this.a;
        pq7 pq7Var = this.b;
        switch (b) {
            case 0:
                long j = this.d;
                ArrayList arrayList = this.c;
                pq7Var.getMessagesStorage().W1(j, -j, arrayList, pq7Var.getMessagesStorage().S0(j, arrayList, false, true, 5, (int) this.e));
                return;
            case 1:
                pq7 pq7Var2 = this.b;
                ArrayList arrayList2 = this.c;
                long j2 = this.d;
                cn.g3(new jl7(pq7Var2, arrayList2, j2, (byte) 1));
                et7 messagesStorage = pq7Var2.getMessagesStorage();
                long j3 = this.e;
                messagesStorage.F(arrayList2, j3);
                pq7Var2.getMessagesStorage().W1(j3, j2, arrayList2, pq7Var2.getMessagesStorage().S0(j3, arrayList2, false, true, 0, 0));
                return;
            default:
                qjc qjcVar = pq7Var.getMessagesController().m4;
                long j4 = this.d;
                long j5 = this.e;
                qjcVar.C(0, j4, j5, false);
                pq7Var.getMessagesStorage().n2(0, j4, j5, false);
                pq7Var.getNotificationCenter().k(312, Long.valueOf(j4), Long.valueOf(j5), 0, this.c);
                return;
        }
    }

    public kl7(pq7 pq7Var, long j, ArrayList arrayList, long j2) {
        this.b = pq7Var;
        this.d = j;
        this.c = arrayList;
        this.e = j2;
    }

    public kl7(pq7 pq7Var, ArrayList arrayList, long j, long j2) {
        this.b = pq7Var;
        this.c = arrayList;
        this.d = j;
        this.e = j2;
    }
}
