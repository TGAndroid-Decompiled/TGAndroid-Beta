package defpackage;

import java.util.ArrayList;
public final class fe7 implements Runnable {
    public final byte a = 2;
    public final lj7 b;
    public final ArrayList c;
    public final long d;
    public final long e;

    public fe7(lj7 lj7Var, long j, long j2, ArrayList arrayList) {
        this.b = lj7Var;
        this.d = j;
        this.e = j2;
        this.c = arrayList;
    }

    @Override
    public final void run() {
        byte b = this.a;
        lj7 lj7Var = this.b;
        switch (b) {
            case 0:
                long j = this.d;
                ArrayList arrayList = this.c;
                lj7Var.getMessagesStorage().W1(j, -j, arrayList, lj7Var.getMessagesStorage().S0(j, arrayList, false, true, 5, (int) this.e));
                return;
            case 1:
                lj7 lj7Var2 = this.b;
                ArrayList arrayList2 = this.c;
                long j2 = this.d;
                bm.f3(new ee7(lj7Var2, arrayList2, j2, (byte) 1));
                zl7 messagesStorage = lj7Var2.getMessagesStorage();
                long j3 = this.e;
                messagesStorage.F(arrayList2, j3);
                lj7Var2.getMessagesStorage().W1(j3, j2, arrayList2, lj7Var2.getMessagesStorage().S0(j3, arrayList2, false, true, 0, 0));
                return;
            default:
                z8c z8cVar = lj7Var.getMessagesController().j4;
                long j4 = this.d;
                long j5 = this.e;
                z8cVar.B(0, j4, j5, false);
                lj7Var.getMessagesStorage().n2(0, j4, j5, false);
                lj7Var.getNotificationCenter().k(308, Long.valueOf(j4), Long.valueOf(j5), 0, this.c);
                return;
        }
    }

    public fe7(lj7 lj7Var, long j, ArrayList arrayList, long j2) {
        this.b = lj7Var;
        this.d = j;
        this.c = arrayList;
        this.e = j2;
    }

    public fe7(lj7 lj7Var, ArrayList arrayList, long j, long j2) {
        this.b = lj7Var;
        this.c = arrayList;
        this.d = j;
        this.e = j2;
    }
}
