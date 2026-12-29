package defpackage;

import java.util.ArrayList;
public final class df7 implements Runnable {
    public final byte a = 2;
    public final mk7 b;
    public final ArrayList c;
    public final long d;
    public final long e;

    public df7(mk7 mk7Var, long j, long j2, ArrayList arrayList) {
        this.b = mk7Var;
        this.d = j;
        this.e = j2;
        this.c = arrayList;
    }

    @Override
    public final void run() {
        byte b = this.a;
        mk7 mk7Var = this.b;
        switch (b) {
            case 0:
                long j = this.d;
                ArrayList arrayList = this.c;
                mk7Var.getMessagesStorage().Y1(j, -j, arrayList, mk7Var.getMessagesStorage().U0(j, arrayList, false, true, 5, (int) this.e));
                return;
            case 1:
                mk7 mk7Var2 = this.b;
                ArrayList arrayList2 = this.c;
                long j2 = this.d;
                nm.h3(new cf7(mk7Var2, arrayList2, j2, (byte) 1));
                cn7 messagesStorage = mk7Var2.getMessagesStorage();
                long j3 = this.e;
                messagesStorage.H(arrayList2, j3);
                mk7Var2.getMessagesStorage().Y1(j3, j2, arrayList2, mk7Var2.getMessagesStorage().U0(j3, arrayList2, false, true, 0, 0));
                return;
            default:
                wwe wweVar = mk7Var.getMessagesController().m4;
                long j4 = this.d;
                long j5 = this.e;
                wweVar.C(0, j4, j5, false);
                mk7Var.getMessagesStorage().p2(0, j4, j5, false);
                mk7Var.getNotificationCenter().k(312, Long.valueOf(j4), Long.valueOf(j5), 0, this.c);
                return;
        }
    }

    public df7(mk7 mk7Var, long j, ArrayList arrayList, long j2) {
        this.b = mk7Var;
        this.d = j;
        this.c = arrayList;
        this.e = j2;
    }

    public df7(mk7 mk7Var, ArrayList arrayList, long j, long j2) {
        this.b = mk7Var;
        this.c = arrayList;
        this.d = j;
        this.e = j2;
    }
}
