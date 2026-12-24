package defpackage;

import java.util.ArrayList;
public final class jf7 implements Runnable {
    public final byte a = 2;
    public final pk7 b;
    public final ArrayList c;
    public final long d;
    public final long e;

    public jf7(pk7 pk7Var, long j, long j2, ArrayList arrayList) {
        this.b = pk7Var;
        this.d = j;
        this.e = j2;
        this.c = arrayList;
    }

    @Override
    public final void run() {
        byte b = this.a;
        pk7 pk7Var = this.b;
        switch (b) {
            case 0:
                long j = this.d;
                ArrayList arrayList = this.c;
                pk7Var.getMessagesStorage().W1(j, -j, arrayList, pk7Var.getMessagesStorage().S0(j, arrayList, false, true, 5, (int) this.e));
                return;
            case 1:
                pk7 pk7Var2 = this.b;
                ArrayList arrayList2 = this.c;
                long j2 = this.d;
                bm.g3(new if7(pk7Var2, arrayList2, j2, (byte) 1));
                en7 messagesStorage = pk7Var2.getMessagesStorage();
                long j3 = this.e;
                messagesStorage.F(arrayList2, j3);
                pk7Var2.getMessagesStorage().W1(j3, j2, arrayList2, pk7Var2.getMessagesStorage().S0(j3, arrayList2, false, true, 0, 0));
                return;
            default:
                sbc sbcVar = pk7Var.getMessagesController().j4;
                long j4 = this.d;
                long j5 = this.e;
                sbcVar.C(0, j4, j5, false);
                pk7Var.getMessagesStorage().n2(0, j4, j5, false);
                pk7Var.getNotificationCenter().k(311, Long.valueOf(j4), Long.valueOf(j5), 0, this.c);
                return;
        }
    }

    public jf7(pk7 pk7Var, long j, ArrayList arrayList, long j2) {
        this.b = pk7Var;
        this.d = j;
        this.c = arrayList;
        this.e = j2;
    }

    public jf7(pk7 pk7Var, ArrayList arrayList, long j, long j2) {
        this.b = pk7Var;
        this.c = arrayList;
        this.d = j;
        this.e = j2;
    }
}
