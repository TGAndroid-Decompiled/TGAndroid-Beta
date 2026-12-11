package defpackage;

import java.util.ArrayList;
public final class fd7 implements Runnable {
    public final byte a = 2;
    public final li7 b;
    public final ArrayList c;
    public final long d;
    public final long e;

    public fd7(li7 li7Var, long j, long j2, ArrayList arrayList) {
        this.b = li7Var;
        this.d = j;
        this.e = j2;
        this.c = arrayList;
    }

    @Override
    public final void run() {
        byte b = this.a;
        li7 li7Var = this.b;
        switch (b) {
            case 0:
                long j = this.d;
                ArrayList arrayList = this.c;
                li7Var.getMessagesStorage().U1(j, -j, arrayList, li7Var.getMessagesStorage().Q0(j, arrayList, false, true, 5, (int) this.e));
                return;
            case 1:
                li7 li7Var2 = this.b;
                ArrayList arrayList2 = this.c;
                long j2 = this.d;
                am.f3(new ed7(li7Var2, arrayList2, j2, (byte) 1));
                zk7 messagesStorage = li7Var2.getMessagesStorage();
                long j3 = this.e;
                messagesStorage.F(arrayList2, j3);
                li7Var2.getMessagesStorage().U1(j3, j2, arrayList2, li7Var2.getMessagesStorage().Q0(j3, arrayList2, false, true, 0, 0));
                return;
            default:
                z6c z6cVar = li7Var.getMessagesController().j4;
                long j4 = this.d;
                long j5 = this.e;
                z6cVar.B(0, j4, j5, false);
                li7Var.getMessagesStorage().k2(0, j4, j5, false);
                li7Var.getNotificationCenter().k(308, Long.valueOf(j4), Long.valueOf(j5), 0, this.c);
                return;
        }
    }

    public fd7(li7 li7Var, long j, ArrayList arrayList, long j2) {
        this.b = li7Var;
        this.d = j;
        this.c = arrayList;
        this.e = j2;
    }

    public fd7(li7 li7Var, ArrayList arrayList, long j, long j2) {
        this.b = li7Var;
        this.c = arrayList;
        this.d = j;
        this.e = j2;
    }
}
