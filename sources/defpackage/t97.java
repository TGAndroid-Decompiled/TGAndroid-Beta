package defpackage;

import java.util.ArrayList;
public final class t97 implements Runnable {
    public final byte a = 2;
    public final ye7 b;
    public final ArrayList c;
    public final long d;
    public final long e;

    public t97(ye7 ye7Var, long j, long j2, ArrayList arrayList) {
        this.b = ye7Var;
        this.d = j;
        this.e = j2;
        this.c = arrayList;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ye7 ye7Var = this.b;
        switch (b) {
            case 0:
                long j = this.d;
                ArrayList arrayList = this.c;
                ye7Var.getMessagesStorage().T1(j, -j, arrayList, ye7Var.getMessagesStorage().P0(j, arrayList, false, true, 5, (int) this.e));
                return;
            case 1:
                ye7 ye7Var2 = this.b;
                ArrayList arrayList2 = this.c;
                long j2 = this.d;
                hm.c3(new s97(ye7Var2, arrayList2, j2, (byte) 1));
                nh7 messagesStorage = ye7Var2.getMessagesStorage();
                long j3 = this.e;
                messagesStorage.F(arrayList2, j3);
                ye7Var2.getMessagesStorage().T1(j3, j2, arrayList2, ye7Var2.getMessagesStorage().P0(j3, arrayList2, false, true, 0, 0));
                return;
            default:
                s1c s1cVar = ye7Var.getMessagesController().h4;
                long j4 = this.d;
                long j5 = this.e;
                s1cVar.B(0, j4, j5, false);
                ye7Var.getMessagesStorage().j2(0, j4, j5, false);
                ye7Var.getNotificationCenter().k(306, Long.valueOf(j4), Long.valueOf(j5), 0, this.c);
                return;
        }
    }

    public t97(ye7 ye7Var, long j, ArrayList arrayList, long j2) {
        this.b = ye7Var;
        this.d = j;
        this.c = arrayList;
        this.e = j2;
    }

    public t97(ye7 ye7Var, ArrayList arrayList, long j, long j2) {
        this.b = ye7Var;
        this.c = arrayList;
        this.d = j;
        this.e = j2;
    }
}
