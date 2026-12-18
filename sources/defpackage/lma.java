package defpackage;

import java.util.ArrayList;
public final class lma implements Runnable {
    public final byte a;
    public final noa b;
    public final long c;
    public final ArrayList d;

    public lma(noa noaVar, long j, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = noaVar;
        this.c = j;
        this.d = arrayList;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ArrayList arrayList = this.d;
        long j = this.c;
        noa noaVar = this.b;
        switch (b) {
            case 0:
                noaVar.getMessagesController().t3(arrayList, j);
                return;
            case 1:
                noaVar.getMessagesController().t3(arrayList, j);
                return;
            default:
                noaVar.getMessagesController().t3(arrayList, j);
                return;
        }
    }
}
