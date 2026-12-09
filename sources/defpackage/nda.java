package defpackage;

import java.util.ArrayList;
public final class nda implements Runnable {
    public final byte a;
    public final qfa b;
    public final long c;
    public final ArrayList d;

    public nda(qfa qfaVar, long j, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = qfaVar;
        this.c = j;
        this.d = arrayList;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ArrayList arrayList = this.d;
        long j = this.c;
        qfa qfaVar = this.b;
        switch (b) {
            case 0:
                qfaVar.getMessagesController().t3(arrayList, j);
                return;
            case 1:
                qfaVar.getMessagesController().t3(arrayList, j);
                return;
            default:
                qfaVar.getMessagesController().t3(arrayList, j);
                return;
        }
    }
}
