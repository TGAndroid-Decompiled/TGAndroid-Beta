package defpackage;

import java.util.ArrayList;
public final class sb7 implements Runnable {
    public final byte a = 2;
    public final yg7 b;
    public final ArrayList c;
    public final long d;
    public final long e;

    public sb7(yg7 yg7Var, long j, long j2, ArrayList arrayList) {
        this.b = yg7Var;
        this.d = j;
        this.e = j2;
        this.c = arrayList;
    }

    @Override
    public final void run() {
        byte b = this.a;
        yg7 yg7Var = this.b;
        switch (b) {
            case 0:
                long j = this.d;
                ArrayList arrayList = this.c;
                yg7Var.getMessagesStorage().T1(j, -j, arrayList, yg7Var.getMessagesStorage().P0(j, arrayList, false, true, 5, (int) this.e));
                return;
            case 1:
                yg7 yg7Var2 = this.b;
                ArrayList arrayList2 = this.c;
                long j2 = this.d;
                ol.d3(new rb7(yg7Var2, arrayList2, j2, (byte) 1));
                oj7 messagesStorage = yg7Var2.getMessagesStorage();
                long j3 = this.e;
                messagesStorage.F(arrayList2, j3);
                yg7Var2.getMessagesStorage().T1(j3, j2, arrayList2, yg7Var2.getMessagesStorage().P0(j3, arrayList2, false, true, 0, 0));
                return;
            default:
                p4c p4cVar = yg7Var.getMessagesController().h4;
                long j4 = this.d;
                long j5 = this.e;
                p4cVar.B(0, j4, j5, false);
                yg7Var.getMessagesStorage().j2(0, j4, j5, false);
                yg7Var.getNotificationCenter().k(306, Long.valueOf(j4), Long.valueOf(j5), 0, this.c);
                return;
        }
    }

    public sb7(yg7 yg7Var, long j, ArrayList arrayList, long j2) {
        this.b = yg7Var;
        this.d = j;
        this.c = arrayList;
        this.e = j2;
    }

    public sb7(yg7 yg7Var, ArrayList arrayList, long j, long j2) {
        this.b = yg7Var;
        this.c = arrayList;
        this.d = j;
        this.e = j2;
    }
}
