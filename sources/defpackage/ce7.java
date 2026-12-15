package defpackage;

import java.util.ArrayList;
public final class ce7 implements Runnable {
    public final byte a = 2;
    public final ij7 b;
    public final ArrayList c;
    public final long d;
    public final long e;

    public ce7(ij7 ij7Var, long j, long j2, ArrayList arrayList) {
        this.b = ij7Var;
        this.d = j;
        this.e = j2;
        this.c = arrayList;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ij7 ij7Var = this.b;
        switch (b) {
            case 0:
                long j = this.d;
                ArrayList arrayList = this.c;
                ij7Var.getMessagesStorage().V1(j, -j, arrayList, ij7Var.getMessagesStorage().R0(j, arrayList, false, true, 5, (int) this.e));
                return;
            case 1:
                ij7 ij7Var2 = this.b;
                ArrayList arrayList2 = this.c;
                long j2 = this.d;
                bm.f3(new be7(ij7Var2, arrayList2, j2, (byte) 1));
                wl7 messagesStorage = ij7Var2.getMessagesStorage();
                long j3 = this.e;
                messagesStorage.F(arrayList2, j3);
                ij7Var2.getMessagesStorage().V1(j3, j2, arrayList2, ij7Var2.getMessagesStorage().R0(j3, arrayList2, false, true, 0, 0));
                return;
            default:
                s8c s8cVar = ij7Var.getMessagesController().j4;
                long j4 = this.d;
                long j5 = this.e;
                s8cVar.B(0, j4, j5, false);
                ij7Var.getMessagesStorage().m2(0, j4, j5, false);
                ij7Var.getNotificationCenter().k(308, Long.valueOf(j4), Long.valueOf(j5), 0, this.c);
                return;
        }
    }

    public ce7(ij7 ij7Var, long j, ArrayList arrayList, long j2) {
        this.b = ij7Var;
        this.d = j;
        this.c = arrayList;
        this.e = j2;
    }

    public ce7(ij7 ij7Var, ArrayList arrayList, long j, long j2) {
        this.b = ij7Var;
        this.c = arrayList;
        this.d = j;
        this.e = j2;
    }
}
