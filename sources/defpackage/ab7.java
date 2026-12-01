package defpackage;

import java.util.ArrayList;
public final class ab7 implements Runnable {
    public final byte a = 2;
    public final fg7 b;
    public final ArrayList c;
    public final long d;
    public final long e;

    public ab7(fg7 fg7Var, long j, long j2, ArrayList arrayList) {
        this.b = fg7Var;
        this.d = j;
        this.e = j2;
        this.c = arrayList;
    }

    @Override
    public final void run() {
        byte b = this.a;
        fg7 fg7Var = this.b;
        switch (b) {
            case 0:
                long j = this.d;
                ArrayList arrayList = this.c;
                fg7Var.getMessagesStorage().T1(j, -j, arrayList, fg7Var.getMessagesStorage().P0(j, arrayList, false, true, 5, (int) this.e));
                return;
            case 1:
                fg7 fg7Var2 = this.b;
                ArrayList arrayList2 = this.c;
                long j2 = this.d;
                gl.d3(new za7(fg7Var2, arrayList2, j2, (byte) 1));
                ui7 messagesStorage = fg7Var2.getMessagesStorage();
                long j3 = this.e;
                messagesStorage.F(arrayList2, j3);
                fg7Var2.getMessagesStorage().T1(j3, j2, arrayList2, fg7Var2.getMessagesStorage().P0(j3, arrayList2, false, true, 0, 0));
                return;
            default:
                s3c s3cVar = fg7Var.getMessagesController().h4;
                long j4 = this.d;
                long j5 = this.e;
                s3cVar.B(0, j4, j5, false);
                fg7Var.getMessagesStorage().j2(0, j4, j5, false);
                fg7Var.getNotificationCenter().k(306, Long.valueOf(j4), Long.valueOf(j5), 0, this.c);
                return;
        }
    }

    public ab7(fg7 fg7Var, long j, ArrayList arrayList, long j2) {
        this.b = fg7Var;
        this.d = j;
        this.c = arrayList;
        this.e = j2;
    }

    public ab7(fg7 fg7Var, ArrayList arrayList, long j, long j2) {
        this.b = fg7Var;
        this.c = arrayList;
        this.d = j;
        this.e = j2;
    }
}
